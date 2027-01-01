package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.3 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Iris wraps the weather method up to 26.2, so this has to be applied first to reach the original code
@Mixin(value = WeatherEffectRenderer.class, priority = 900)
public abstract class WeatherEffectRendererMixin {
    //? if >=26.1 {
    @ModifyExpressionValue(method = ParticleTargets.WEATHER_METHOD, at = @At(value = "FIELD", target = "Lcom/mojang/blaze3d/vertex/DefaultVertexFormat;PARTICLE:" + ParticleTargets.VERTEX_FORMAT))
    private VertexFormat irisAdditions$extendWeatherFormat(VertexFormat format) {
        return ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }
    //?}

    //? if >=1.21.5 {
    @Inject(method = "render*", at = @At("HEAD"))
    private void irisAdditions$enterVanillaRender(CallbackInfo ci) {
        ParticleFormat.enterVanillaRender();
    }

    @Inject(method = "render*", at = @At("RETURN"))
    private void irisAdditions$exitVanillaRender(CallbackInfo ci) {
        ParticleFormat.exitVanillaRender();
    }
    //?}

    // Rain is always prepared first and snow second
    @Inject(method = ParticleTargets.WEATHER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;" + ParticleTargets.WEATHER_INSTANCES, ordinal = 0))
    private void irisAdditions$setRainId(CallbackInfo ci) {
        ParticleIds.setRain();
    }

    @Inject(method = ParticleTargets.WEATHER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;" + ParticleTargets.WEATHER_INSTANCES, ordinal = 1))
    private void irisAdditions$setSnowId(CallbackInfo ci) {
        ParticleIds.setSnow();
    }

    @Inject(method = ParticleTargets.WEATHER_METHOD, at = @At("RETURN"))
    private void irisAdditions$resetId(CallbackInfo ci) {
        ParticleIds.setCurrent(0);
    }
}
//?}
