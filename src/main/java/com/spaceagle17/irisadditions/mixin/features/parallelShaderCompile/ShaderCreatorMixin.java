package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if <26.3 {
/*import com.spaceagle17.irisadditions.iris.ParallelShaderCompile;
import net.irisshaders.iris.pipeline.programs.ShaderCreator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if <1.21.2 {
/^import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.irisshaders.iris.pipeline.programs.ExtendedShader;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
^///?} else {
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.lwjgl.opengl.GL20C;
//?}

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderCreator.class, remap = false)
public abstract class ShaderCreatorMixin {
    //? if <1.21.2 {
    /^@Inject(method = "create", at = @At(value = "NEW", target = "net/irisshaders/iris/pipeline/programs/ExtendedShader"), cancellable = true)
    private static void irisAdditions$submitWhileWarming(CallbackInfoReturnable<ExtendedShader> cir, @Local Map<PatchShaderType, String> sources,
                                                         @Local(argsOnly = true) VertexFormat format) {
        if (!ParallelShaderCompile.isWarming()) return;
        ParallelShaderCompile.submit(sources, format);
        cir.setReturnValue(null);
    }
    ^///?} else {
    // Asking for a compile result and linking both wait for the compile, so the driver got the shaders one by one.
    @WrapOperation(method = "createShader", at = @At(value = "INVOKE", target = "getShaderInfoLog(I)Ljava/lang/String;"))
    private static String irisAdditions$skipInfoLog(int shader, Operation<String> original) {
        return ParallelShaderCompile.deferring ? "" : original.call(shader);
    }

    @WrapOperation(method = "createShader", at = @At(value = "INVOKE", target = "glGetShaderi(II)I"))
    private static int irisAdditions$skipStatus(int shader, int name, Operation<Integer> original) {
        return ParallelShaderCompile.deferring ? GL20C.GL_TRUE : original.call(shader, name);
    }

    @WrapWithCondition(method = "link", at = @At(value = "INVOKE", target = "glLinkProgram(I)V"))
    private static boolean irisAdditions$linkLater(int program) {
        return !ParallelShaderCompile.deferring;
    }

    //? if <1.21.5 {
    /^// Iris detaches right after linking, here the shaders are needed for the link which comes later
    @WrapWithCondition(method = "link", at = @At(value = "INVOKE", target = "detachIfValid(II)V"))
    private static boolean irisAdditions$detachLater(int program, int shader) {
        return !ParallelShaderCompile.deferring;
    }
    ^///?}
    //?}
}
*///?}
