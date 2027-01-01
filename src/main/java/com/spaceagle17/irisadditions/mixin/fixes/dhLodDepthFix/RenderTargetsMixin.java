package com.spaceagle17.irisadditions.mixin.fixes.dhLodDepthFix;

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.targets.RenderFramebuffer;
import net.irisshaders.iris.targets.RenderTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// https://github.com/IrisShaders/Iris/pull/3600
@Mixin(value = RenderTargets.class, remap = false)
public abstract class RenderTargetsMixin {
    @Shadow
    private GpuTexture currentDepthTexture;

    @Inject(method = "resizeIfNeeded", at = @At("HEAD"))
    private void irisAdditions$storePreviousDepth(CallbackInfoReturnable<Boolean> cir,
                                                  @Share("previousDepthTexture") LocalRef<GpuTexture> previousDepthTexture) {
        previousDepthTexture.set(currentDepthTexture);
    }

    // The slice skips the 2 addDepthAttachment calls before the loop over all framebuffers
    @WrapWithCondition(method = "resizeIfNeeded",
            slice = @Slice(from = @At(value = "FIELD", target = "Lnet/irisshaders/iris/targets/RenderTargets;ownedFramebuffers:Ljava/util/List;")),
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/targets/RenderFramebuffer;addDepthAttachment(Lcom/mojang/renderpearl/api/textures/GpuTexture;)V"))
    private boolean irisAdditions$onlyReplaceMainDepth(RenderFramebuffer framebuffer, GpuTexture depthTexture,
                                                       @Share("previousDepthTexture") LocalRef<GpuTexture> previousDepthTexture) {
        return !Fixes.DH_LOD_DEPTH.isEnabled() || framebuffer.getDepthView().texture() == previousDepthTexture.get();
    }
}
//?}
