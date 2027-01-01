package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=26.2 {
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.minecraft.client.renderer.feature.QuadParticleFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(QuadParticleFeatureRenderer.class)
public abstract class QuadParticleFeatureRendererMixin {
    @Inject(method = {"prepareGroup", "executeGroup"}, at = @At("HEAD"))
    private void irisAdditions$enterVanillaRender(CallbackInfo ci) {
        ParticleFormat.enterVanillaRender();
    }

    @Inject(method = {"prepareGroup", "executeGroup"}, at = @At("RETURN"))
    private void irisAdditions$exitVanillaRender(CallbackInfo ci) {
        ParticleFormat.exitVanillaRender();
    }
}
//?}
