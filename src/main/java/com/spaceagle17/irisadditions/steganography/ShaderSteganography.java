package com.spaceagle17.irisadditions.steganography;

import com.mojang.blaze3d.platform.NativeImage;
import com.spaceagle17.irisadditions.core.log.Log;
import net.irisshaders.iris.Iris;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * PNG file I/O and pixel embedding for LSB steganography. Reads/writes
 * screenshot pixels via LWJGL's STBImage (not java.awt/ImageIO, since Minecraft disables AWT
 * headless mode) and via {@code NativeImage} accessors, delegating the actual bit
 * packing to {@link SteganographyCodec}.
 */
public class ShaderSteganography {
    // Usable channels per pixel for capacity estimation, blue only (lowest luminance
    // contribution), red/green/alpha deliberately left untouched.
    public static final int BITS_PER_PIXEL = SteganographyCodec.BITS_PER_PIXEL;

    // Byte offset of blue within an STBImage-decoded RGB triplet, and bit-shift of blue within a
    // packed color int. Minecraft 1.21.2+ uses ARGB (Blue=0), older versions ABGR (Red=0, Green=8, Blue=16)
    private static final int BLUE_BYTE_OFFSET = 2;
    //? if <1.21.2 {
    /*private static final int BLUE_BIT_SHIFT = 16;
    *///?} else {
    private static final int BLUE_BIT_SHIFT = 0;
    //?}

    private ShaderSteganography() {
    }

    private static void debugLog(String message) {
        Log.debug("[ShaderSteganography] " + message);
    }

    /**
     * Reads the current shaderpack's .txt settings file (if any) and returns it as a UTF-8
     * string, or null if no shaderpack is loaded or no settings file exists for it.
     */
    public static String readEmbeddableText() {
        String shaderpackName = Iris.getCurrentPackName();
        Path settingsTextPath = Iris.getShaderpacksDirectory().resolve(shaderpackName + ".txt");
        if (!Files.exists(settingsTextPath)) {
            debugLog("No shader settings file for '" + shaderpackName + "' (looked for " + settingsTextPath.getFileName() + "), nothing to embed");
            return null;
        }

        try {
            byte[] bytes = Files.readAllBytes(settingsTextPath);
            String text = new String(bytes, StandardCharsets.UTF_8);
            debugLog("Read " + bytes.length + " byte shader settings file for '" + shaderpackName + "'");
            return text;
        } catch (IOException e) {
            debugLog("Failed to read shader settings file " + settingsTextPath + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Reads a PNG file's pixels via LWJGL's STBImage (not java.awt/ImageIO because MC disables AWT headless mode)
     * and extracts any embedded text payload via {@link SteganographyCodec#decode(byte[])}.
     *
     * @param pngFile path to a PNG file, e.g. a saved screenshot
     * @return the embedded text, or null if the file couldn't be read/decoded, or had no valid payload
     */
    public static String decodeFromPngFile(Path pngFile) {
        if (pngFile == null || !Files.exists(pngFile)) {
            debugLog("decodeFromPngFile() called with a missing/null file: " + pngFile);
            return null;
        }

        ByteBuffer pixels = null;
        try {
            byte[] fileBytes = Files.readAllBytes(pngFile);

            // STBImage requires a direct native buffer (not heap-backed byte[] or ByteBuffer.wrap()).
            ByteBuffer fileBuffer = ByteBuffer.allocateDirect(fileBytes.length);
            fileBuffer.put(fileBytes).flip();

            // Must use LWJGL BufferUtils (native-endian) instead of JDK ByteBuffer.allocateDirect()
            // (big-endian default), preventing silent byte-swapping to garbage on x86/x64 little-endian systems.
            IntBuffer widthBuf = BufferUtils.createIntBuffer(1);
            IntBuffer heightBuf = BufferUtils.createIntBuffer(1);
            IntBuffer channelsInFileBuf = BufferUtils.createIntBuffer(1);

            // desired_channels=3 forces STBImage to output normalized sequential RGB bytes, dropping alpha, exactly what we want!
            pixels = STBImage.stbi_load_from_memory(fileBuffer, widthBuf, heightBuf, channelsInFileBuf, 3);
            if (pixels == null) {
                debugLog("STBImage failed to decode " + pngFile + ": " + STBImage.stbi_failure_reason());
                return null;
            }

            int width = widthBuf.get(0);
            int height = heightBuf.get(0);

            // Uses absolute indexed get(i) rather than relative bulk get(channelData). Relative gets advance
            // position to capacity, causing stbi_image_free() to free the wrong pointer and trigger native
            // STATUS_HEAP_CORRUPTION crashes without JVM crash logs. Yes. That was fun :D
            // Stride-3, offset 2: pulls only the blue byte of every pixel out of the interleaved
            // R,G,B,R,G,B,... buffer STBImage returns.
            byte[] channelData = new byte[width * height * BITS_PER_PIXEL];
            for (int i = 0; i < channelData.length; i++) {
                channelData[i] = pixels.get(i * 3 + BLUE_BYTE_OFFSET);
            }

            String text = SteganographyCodec.decode(channelData);
            debugLog("Decoded " + pngFile.getFileName() + " (" + width + "x" + height + "): "
                    + (text != null ? "found payload" : "no payload"));
            return text;
        } catch (IOException e) {
            debugLog("Failed to read " + pngFile + ": " + e.getMessage());
            return null;
        } catch (Throwable t) {
            // STBImage/native-buffer issues (corrupt file, unsupported format, etc.) must
            // never crash the caller - fail gracefully instead.
            debugLog("Unexpected error decoding " + pngFile + ": " + t);
            return null;
        } finally {
            if (pixels != null) {
                STBImage.stbi_image_free(pixels);
            }
        }
    }

    /**
     * Embeds {@code text} into image pixels starting at (0,0), modifying only required pixels.
     * <p>
     * Performs two passes: reads and caches packed colors while extracting RGB channel bytes for
     * {@link SteganographyCodec#encode}, then merges modified channel LSBs back into cached
     * colors and sets them on the image.
     *
     * @param image            Target image instance.
     * @param width            Image width in pixels.
     * @param height           Image height in pixels.
     * @param text             Text payload to embed.
     * @param isEuphoriaShader Whether current shaderpack is Euphoria Patches.
     * @return {@code true} if payload was embedded; {@code false} if aborted or failed (image untouched).
     */
    public static boolean embedIntoImage(NativeImage image, int width, int height, String text, boolean isEuphoriaShader) {
        if (image == null) {
            debugLog("embedIntoImage() called with a null image, aborting");
            return false;
        }
        if (!SteganographyCodec.hasCapacity(width, height, text)) {
            return false; // hasCapacity() already logged why
        }

        long neededBitsLong = SteganographyCodec.requiredChannelBits(text);
        if (neededBitsLong > Integer.MAX_VALUE - BITS_PER_PIXEL) {
            // Guards (int) cast against integer overflow wrapping.
            debugLog("Required capacity absurdly large (" + neededBitsLong + " bits), aborting");
            return false;
        }
        int neededBits = (int) neededBitsLong;
        int pixelsNeeded = (neededBits + BITS_PER_PIXEL - 1) / BITS_PER_PIXEL; // ceil division

        int[] originalPixels = new int[pixelsNeeded];
        byte[] channelData = new byte[neededBits];

        try {
            int filled = 0;
            for (int pixelIndex = 0; pixelIndex < pixelsNeeded; pixelIndex++) {
                int x = pixelIndex % width;
                int y = pixelIndex / width;
                int packed = getPixel(image, x, y);
                originalPixels[pixelIndex] = packed;

                if (filled < neededBits) {
                    // Blue channel byte only
                    channelData[filled++] = (byte) (packed >>> BLUE_BIT_SHIFT);
                }
            }

            if (!SteganographyCodec.encode(channelData, text, isEuphoriaShader)) {
                return false; // encode() already logged why
            }

            filled = 0;
            for (int pixelIndex = 0; pixelIndex < pixelsNeeded; pixelIndex++) {
                int x = pixelIndex % width;
                int y = pixelIndex / width;
                int packed = originalPixels[pixelIndex];

                if (filled < neededBits) {
                    int newByteValue = channelData[filled++] & 0xFF;
                    // 1. (0xFF << shift) creates a byte mask over the blue channel
                    // 2. ~ zeroes out blue while keeping the other 3 bytes intact
                    // 3. | splices the updated blue byte into the zeroed slot
                    packed = (packed & ~(0xFF << BLUE_BIT_SHIFT)) | (newByteValue << BLUE_BIT_SHIFT);
                }

                setPixel(image, x, y, packed);
            }

            debugLog("Embedded payload into " + pixelsNeeded + " pixel(s) starting at (0,0)");
            return true;
        } catch (Throwable t) {
            debugLog("Failed to embed payload: " + t);
            return false;
        }
    }

    /**
     * Reads active shader settings and embeds them into the image via NativeImage mixins.
     * @return {@code true} if settings were embedded, {@code false} if absent or failed.
     */
    public static boolean embedCurrentShaderSettings(NativeImage image, int width, int height) {
        String text = readEmbeddableText();
        if (text == null) {
            return false; // readEmbeddableText() already logged why
        }
        // Euphoria Patches shaders cannot be detected without Euphoria Patcher
        return embedIntoImage(image, width, height, text, false);
    }

    private static int getPixel(NativeImage image, int x, int y) {
        //? if <1.21.2 {
        /*return image.getPixelRGBA(x, y);
        *///?} else {
        return image.getPixel(x, y);
        //?}
    }

    private static void setPixel(NativeImage image, int x, int y, int color) {
        //? if <1.21.2 {
        /*image.setPixelRGBA(x, y, color);
        *///?} else {
        image.setPixel(x, y, color);
        //?}
    }
}
