package com.spaceagle17.irisadditions.mixin.features.shaderSettingsInScreenshots;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.steganography.ShaderSteganography;
import net.irisshaders.iris.gui.screen.ShaderPackScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Locale;

// Make png shader settings files work with Iris, we decode the embedded config file if there is any and use iris importPackOptions to load it.
@Mixin(value = ShaderPackScreen.class, remap = false)
public abstract class ShaderPackScreenMixin {
    @WrapOperation(
            method = "importPackOptions",
            at = @At(value = "INVOKE", target = "Ljava/nio/file/Files;newInputStream(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;")
    )
    private InputStream irisAdditions$readEmbeddedSettings(Path file, OpenOption[] options, Operation<InputStream> original) {
        if (Features.SHADER_SETTINGS_IN_SCREENSHOTS.isEnabled() && file.toString().toLowerCase(Locale.ROOT).endsWith(".png")) {
            String settings = ShaderSteganography.decodeFromPngFile(file);
            if (settings != null) {
                irisAdditions$debugLog("Substituting decoded preset text for dropped PNG: " + file.getFileName());
                // Properties read ISO-8859-1
                return new ByteArrayInputStream(settings.getBytes(StandardCharsets.ISO_8859_1));
            }
        }
        return original.call(file, options);
    }

    @Unique
    private static void irisAdditions$debugLog(String message) {
        Log.debug("[ShaderPackScreenMixin] " + message);
    }
}
