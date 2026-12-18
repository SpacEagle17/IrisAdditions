package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if <1.21.2 {
/*import com.spaceagle17.irisadditions.particles.ParticleIds;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
    // The texture is set right before each buffer is started, so it tells which weather the next vertices are
    @Inject(method = "renderSnowAndRain*", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/LevelRenderer;RAIN_LOCATION:Lnet/minecraft/resources/ResourceLocation;"))
    private void irisAdditions$setRainId(CallbackInfo ci) {
        ParticleIds.setRain();
    }

    @Inject(method = "renderSnowAndRain*", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/LevelRenderer;SNOW_LOCATION:Lnet/minecraft/resources/ResourceLocation;"))
    private void irisAdditions$setSnowId(CallbackInfo ci) {
        ParticleIds.setSnow();
    }

    @Inject(method = "renderSnowAndRain*", at = @At("RETURN"))
    private void irisAdditions$resetId(CallbackInfo ci) {
        ParticleIds.setCurrent(0);
    }
}
*///?}
