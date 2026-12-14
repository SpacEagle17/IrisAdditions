package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if <1.21.2 {
/*import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.iris.ParallelShaderCompile;
import net.irisshaders.iris.pipeline.programs.ExtendedShader;
import net.irisshaders.iris.pipeline.programs.ShaderCreator;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderCreator.class, remap = false)
public abstract class ShaderCreatorMixin {
    @Inject(method = "create", at = @At(value = "NEW", target = "net/irisshaders/iris/pipeline/programs/ExtendedShader"), cancellable = true)
    private static void irisAdditions$submitWhileWarming(CallbackInfoReturnable<ExtendedShader> cir, @Local Map<PatchShaderType, String> sources,
                                                         @Local(argsOnly = true) VertexFormat format) {
        if (!ParallelShaderCompile.isWarming()) return;
        ParallelShaderCompile.submit(sources, format);
        cir.setReturnValue(null);
    }
}
*///?}
