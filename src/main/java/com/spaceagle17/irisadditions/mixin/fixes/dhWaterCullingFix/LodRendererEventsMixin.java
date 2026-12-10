package com.spaceagle17.irisadditions.mixin.fixes.dhWaterCullingFix;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import org.lwjgl.opengl.GL46C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if <1.21.5 {
/^import com.mojang.blaze3d.platform.GlStateManager;
^///?} else {
import com.mojang.blaze3d.opengl.GlStateManager;
//?}

// Adapted from Iris by jeseibel (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3394
// $13 is the DhApiBeforeRenderPassEvent
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(targets = "net.irisshaders.iris.compat.dh.LodRendererEvents$13", remap = false)
public abstract class LodRendererEventsMixin {
    @WrapOperation(method = "beforeRender", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL46C;glDisable(I)V"))
    private void irisAdditions$disableCullThroughStateManager(int target, Operation<Void> original) {
        if (Fixes.DH_WATER_CULLING.isEnabled() && target == GL46C.GL_CULL_FACE) {
            GlStateManager._disableCull();
        } else {
            original.call(target);
        }
    }
}
*///?}
