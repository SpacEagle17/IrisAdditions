package com.spaceagle17.irisadditions.mixin.fixes.dhLodDepthFix;

//? if <26.3 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.compat.dh.DHCompatInternal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// https://github.com/IrisShaders/Iris/pull/3600
@Mixin(value = DHCompatInternal.class, remap = false)
public abstract class DHCompatInternalMixin {
    @Shadow
    private int storedDepthTex;

    @Inject(method = "reconnectDHTextures", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/compat/dh/DHCompatInternal;createDepthTex(II)V"))
    private void irisAdditions$reattachDhDepth(int depthTex, CallbackInfo ci) {
        if (Fixes.DH_LOD_DEPTH.isEnabled()) {
            storedDepthTex = -1;
        }
    }
}
*///?}
