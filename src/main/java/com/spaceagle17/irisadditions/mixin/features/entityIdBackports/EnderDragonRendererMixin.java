package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.spaceagle17.irisadditions.entityids.DeathRayRenderTypes;
import net.minecraft.client.renderer.entity.EnderDragonRenderer;
//? if >=1.21.11 {
import net.minecraft.client.renderer.rendertype.RenderType;
//?} else {
/*import net.minecraft.client.renderer.RenderType;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@Mixin(EnderDragonRenderer.class)
public abstract class EnderDragonRendererMixin {
    // dragon_death_rays, as in Euphoria Patcher. 26.2 removed the second render type
    @ModifyExpressionValue(
            //? if >=1.21.9 {
            method = "submit",
            //?} else {
            /*method = "render",
            *///?}
            at = {
                    //? if >=26.2 {
                    @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;dragonRays()Lnet/minecraft/client/renderer/rendertype/RenderType;")
                    //?} else if >=1.21.11 {
                    /*@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;dragonRays()Lnet/minecraft/client/renderer/rendertype/RenderType;"),
                    @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;dragonRaysDepth()Lnet/minecraft/client/renderer/rendertype/RenderType;")
                    *///?} else if >=1.20.5 {
                    /*@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;dragonRays()Lnet/minecraft/client/renderer/RenderType;"),
                    @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;dragonRaysDepth()Lnet/minecraft/client/renderer/RenderType;")
                    *///?} else {
                    /*@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;lightning()Lnet/minecraft/client/renderer/RenderType;")
                    *///?}
            }
    )
    private RenderType irisAdditions$deathRaysId(RenderType original) {
        return DeathRayRenderTypes.wrap(original);
    }

    //? if <1.20.5 {
    /*// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
    // https://github.com/IrisShaders/Iris/commit/04cdb326b85308652c31fbf6bf7b556f81f64741
    @Inject(method = "renderCrystalBeams", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"))
    private static void irisAdditions$beginEndBeamId(CallbackInfo ci) {
        ShaderEntityIds.END_CRYSTAL_BEAM.begin();
    }

    @Inject(method = "renderCrystalBeams", at = @At("RETURN"))
    private static void irisAdditions$endEndBeamId(CallbackInfo ci) {
        ShaderEntityIds.END_CRYSTAL_BEAM.end();
    }
    *///?}
}
