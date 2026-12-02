package com.spaceagle17.irisadditions.mixin.features.shaderSettingsInScreenshots;

import com.mojang.blaze3d.platform.NativeImage;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.steganography.NativeImageEmbedHelper;
import net.minecraft.client.Screenshot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
//? if <1.21.5 {
/*import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
*///?} else {
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Consumer;
//?}

@Mixin(Screenshot.class)
public abstract class ScreenshotMixin {
    //? if <1.21.5 {
    /*@Inject(method = "takeScreenshot(Lcom/mojang/blaze3d/pipeline/RenderTarget;)Lcom/mojang/blaze3d/platform/NativeImage;", at = @At("RETURN"))
    private static void irisAdditions$markImage(RenderTarget target, CallbackInfoReturnable<NativeImage> cir) {
        NativeImage image = cir.getReturnValue();
        NativeImageEmbedHelper.markAsScreenshot(image);
        irisAdditions$debugLog("Marked NativeImage as screenshot (1-arg synchronous takeScreenshot return): " + image);
    }
    *///?} else if <1.21.8 {
    /*@ModifyVariable(
            method = "takeScreenshot(Lcom/mojang/blaze3d/pipeline/RenderTarget;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private static Consumer<NativeImage> irisAdditions$markImage(Consumer<NativeImage> callback) {
        return image -> {
            NativeImageEmbedHelper.markAsScreenshot(image);
            irisAdditions$debugLog("Marked NativeImage as screenshot: " + image);
            callback.accept(image);
        };
    }
    *///?} else {
    // The version without the size delegates to this one
    @ModifyVariable(
            method = "takeScreenshot(Lcom/mojang/blaze3d/pipeline/RenderTarget;ILjava/util/function/Consumer;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private static Consumer<NativeImage> irisAdditions$markImage(Consumer<NativeImage> callback) {
        return image -> {
            NativeImageEmbedHelper.markAsScreenshot(image);
            irisAdditions$debugLog("Marked NativeImage as screenshot: " + image);
            callback.accept(image);
        };
    }
    //?}

    @Unique
    private static void irisAdditions$debugLog(String message) {
        Log.debug("[ScreenshotMixin] " + message);
    }
}
