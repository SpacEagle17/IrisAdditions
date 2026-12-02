package com.spaceagle17.irisadditions.steganography;

import com.mojang.blaze3d.platform.NativeImage;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;

import java.io.File;
import java.nio.file.Path;
import java.util.WeakHashMap;
import java.util.Collections;
import java.util.Set;

public final class NativeImageEmbedHelper {
    private NativeImageEmbedHelper() {
    }

    private static void debugLog(String message) {
        Log.debug("[NativeImageEmbedHelper] " + message);
    }

    private static final Set<NativeImage> MARKED_SCREENSHOTS = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    // Mark screenshots via our screenshot mixins
    public static void markAsScreenshot(NativeImage nativeImage) {
        if (nativeImage != null) {
            MARKED_SCREENSHOTS.add(nativeImage);
        }
    }

    // writeToFile(File) always delegates to writeToFile(Path), so only the Path one is hooked
    public static void embed(NativeImage nativeImage, Path path) {
        embed(nativeImage, path.toFile());
    }

    /**
     * @param nativeImage The NativeImage instance being written, if known (may be null - falls
     *                    back to the path check alone).
     * @param file        The file the image is being written to.
     */
    public static boolean isNotScreenshotFile(NativeImage nativeImage, File file) {
        if (nativeImage != null && MARKED_SCREENSHOTS.contains(nativeImage)) {
            debugLog("Marked NativeImage is a screenshot: " + file.getAbsolutePath());
            return false;
        } else {
            debugLog("NativeImage is not marked as a screenshot: " + (file != null ? file.getAbsolutePath() : "null"));
        }

        if (file == null) return true;
        File parent = file.getParentFile();
        if (parent == null) return true;
        return !"screenshots".equalsIgnoreCase(parent.getName());
    }

    /**
     * Embeds the current shaderpack's settings (if any) into the screenshot's pixels
     * via LSB steganography, right before it's serialized to disk.
     *
     * @param nativeImage The NativeImage instance
     * @param file        The file to which the image is being written
     */
    public static void embed(NativeImage nativeImage, File file) {
        if (isNotScreenshotFile(nativeImage, file)) return;

        if (!Features.SHADER_SETTINGS_IN_SCREENSHOTS.isEnabled()) {
            debugLog("Screenshot settings embedding is disabled in config, skipping embed");
            return;
        }

        try {
            int width = nativeImage.getWidth();
            int height = nativeImage.getHeight();

            boolean embedded = ShaderSteganography.embedCurrentShaderSettings(nativeImage, width, height);
            debugLog("Embed attempt finished (embedded=" + embedded + ") for " + width + "x" + height + " image");
        } catch (Throwable t) {
            debugLog("Failed to embed settings, skipping embed: " + t);
        }
    }
}
