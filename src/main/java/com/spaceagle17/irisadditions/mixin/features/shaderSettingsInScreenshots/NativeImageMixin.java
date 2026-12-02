package com.spaceagle17.irisadditions.mixin.features.shaderSettingsInScreenshots;

import com.mojang.blaze3d.platform.NativeImage;
import com.spaceagle17.irisadditions.steganography.NativeImageEmbedHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.file.Path;

// Embeds the current shaderpack's companion preset text (if any) into the screenshot's pixels
// via LSB steganography, right before it's serialized to disk
@Mixin(NativeImage.class)
public abstract class NativeImageMixin {
    // writeToFile(File) always delegates to this one
    @Inject(method = "writeToFile(Ljava/nio/file/Path;)V", at = @At("HEAD"))
    private void irisAdditions$onWriteToPath(Path path, CallbackInfo ci) {
        NativeImageEmbedHelper.embed((NativeImage) (Object) this, path);
    }
}
