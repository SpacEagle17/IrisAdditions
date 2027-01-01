package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=26.3 {
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.iris.pipeline.IrisPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = IrisPipelines.class, remap = false)
public abstract class IrisPipelinesMixin {
    @Inject(method = {"preparePrograms", "preparePipelines"}, at = @At("HEAD"))
    private static void irisAdditions$enterVanillaRender(CallbackInfo ci) {
        ParticleFormat.enterVanillaRender();
    }

    @Inject(method = {"preparePrograms", "preparePipelines"}, at = @At("RETURN"))
    private static void irisAdditions$exitVanillaRender(CallbackInfo ci) {
        ParticleFormat.exitVanillaRender();
    }
}
//?}
