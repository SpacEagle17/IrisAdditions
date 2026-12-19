package com.spaceagle17.irisadditions.mixin.fixes.centerDepthSmoothFix;

//? if >=26.2 <26.3 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.pathways.CenterDepthSampler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// https://github.com/IrisShaders/Iris/commit/08a344bc0fc48722b4b13a3d5a3ae45b9f88ea0b
@Mixin(value = CenterDepthSampler.class, remap = false)
public abstract class CenterDepthSamplerMixin {
    @ModifyArg(method = "<init>", index = 3, at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/gl/program/ProgramBuilder;begin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/common/collect/ImmutableSet;)Lnet/irisshaders/iris/gl/program/ProgramBuilder;"))
    private String irisAdditions$undoReversedDepth(String fragment) {
        return Fixes.CENTER_DEPTH_SMOOTH.isEnabled()
                ? fragment.replace("currentDepth = texture(", "currentDepth = 1.0 - texture(")
                : fragment;
    }
}
*///?}
