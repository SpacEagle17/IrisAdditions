package com.spaceagle17.irisadditions.mixin.features.programBackports.shadow_beaconbeam;

import com.spaceagle17.irisadditions.core.program.BackportedPrograms;
import com.spaceagle17.irisadditions.core.properties.ShaderPropertiesToggles;
import com.spaceagle17.irisadditions.mixin.shaderProperties.ShaderPackAccessor;
import com.spaceagle17.irisadditions.programs.BeaconBeamShadow;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.shadows.ShadowRenderingState;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris (LGPL-3.0), changed for IrisAdditions in 2027. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3475
// A lower priority than Iris's mixin, so that this runs before its check at the start of the same method
@Mixin(value = BeaconRenderer.class, priority = 500)
public abstract class BeaconRendererMixin {
    //? if <1.20.5 {
    /*@Inject(method = "renderBeaconBeam(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/resources/ResourceLocation;FFJII[FFF)V",
            at = @At("HEAD"))
    *///?} elif <1.21.9 {
    /*@Inject(method = "renderBeaconBeam(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/resources/ResourceLocation;FFJIIIFF)V",
            at = @At("HEAD"))
    *///?} elif <1.21.11 {
    /*@Inject(method = "submitBeaconBeam(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/resources/ResourceLocation;FFIIIFF)V",
            at = @At("HEAD"))
    *///?} else {
    @Inject(method = "submitBeaconBeam(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/resources/Identifier;FFIIIFF)V",
            at = @At("HEAD"))
    //?}
    private static void irisAdditions$keepShadowBeam(CallbackInfo ci) {
        BeaconBeamShadow.keepBeam = BackportedPrograms.INSTANCE.isNeeded("shadow_beaconbeam")
                && ShadowRenderingState.areShadowsCurrentlyBeingRendered()
                && Iris.getCurrentPack().map(pack -> {
                    Object properties = ((ShaderPackAccessor) pack).irisAdditions$getShaderProperties();
                    return ((ShaderPropertiesToggles.Holder) properties).irisAdditions$getToggles().beaconBeamShadow;
                }).orElse(false);
    }
}
