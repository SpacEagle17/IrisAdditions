package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.pipeline.transform.parameter.SodiumParameters;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Patching changes the type after the cache key was made, so the warm up and every reload would patch all shaders again
// https://github.com/IrisShaders/Iris/commit/b4e0e105627c01ec32f8bf607630f9e92c20addf
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = Parameters.class, remap = false)
public abstract class ParametersMixin {
    @ModifyExpressionValue(method = {"hashCode", "equals"}, at = @At(value = "FIELD",
            target = "Lnet/irisshaders/iris/pipeline/transform/parameter/Parameters;type:Lnet/irisshaders/iris/pipeline/transform/PatchShaderType;"))
    private PatchShaderType irisAdditions$ignoreType(PatchShaderType type) {
        return Features.PARALLEL_SHADER_COMPILE.isEnabled() && !((Object) this instanceof SodiumParameters) ? null : type;
    }
}
*///?}
