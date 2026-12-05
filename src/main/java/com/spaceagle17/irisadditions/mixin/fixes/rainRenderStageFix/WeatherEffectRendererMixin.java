package com.spaceagle17.irisadditions.mixin.fixes.rainRenderStageFix;

//? if >=1.21.4 <=1.21.11 {
/*import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.Iris;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherEffectRendererMixin {
    // The rain is only buffered here and drawn after Iris switches to the world border stage, so draw it right away
    @Inject(method = "render", at = @At("RETURN"))
    private void irisAdditions$drawRainInItsStage(CallbackInfo ci, @Local(argsOnly = true) MultiBufferSource source) {
        if (Fixes.RAIN_RENDER_STAGE.isEnabled() && Iris.isPackInUseQuick()
                && source instanceof MultiBufferSource.BufferSource buffers) {
            buffers.endBatch();
        }
    }
}
*///?}
