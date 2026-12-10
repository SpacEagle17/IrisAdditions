package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.gl.program.ComputeProgram;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import net.irisshaders.iris.uniforms.custom.cached.CachedUniform;
import org.apache.commons.lang3.ArrayUtils;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.function.Consumer;

// https://github.com/IrisShaders/Iris/pull/3536
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin {
    @Shadow
    @Final
    private ShaderPack pack;

    @Shadow
    @Final
    private CustomUniforms customUniforms;

    @Unique
    private int irisAdditions$setupChangeCount;

    @WrapOperation(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/uniforms/custom/CustomUniforms$Builder;build([Ljava/util/function/Consumer;)Lnet/irisshaders/iris/uniforms/custom/CustomUniforms;"
            )
    )
    private CustomUniforms irisAdditions$addRealtimeUniforms(
            CustomUniforms.Builder builder, Consumer<UniformHolder>[] uniforms, Operation<CustomUniforms> original,
            @Local(argsOnly = true) ProgramSet programSet) {
        RealtimeSettings settings = RealtimePacks.of(programSet.getPack().getShaderPackOptions());
        if (settings.isEmpty()) return original.call(builder, uniforms);

        return original.call(builder, ArrayUtils.add(uniforms, settings::registerUniforms));
    }

    @WrapOperation(
            method = "<init>",
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/uniforms/custom/CustomUniforms;optimise()V")
    )
    private void irisAdditions$updateRealtimeForSetup(CustomUniforms uniforms, Operation<Void> original) {
        original.call(uniforms);

        RealtimeSettings realtime = RealtimePacks.of(pack.getShaderPackOptions());
        for (String name : realtime.uniformNames()) {
            CachedUniform uniform = ((CustomUniformsAccessor) customUniforms).irisAdditions$getInputHolder().getUniform(name);

            if (uniform != null) {
                uniform.update();
            }
        }
        irisAdditions$setupChangeCount = realtime.changeCount();
    }

    @ModifyVariable(
            method = "beginLevelRendering",
            at = @At("LOAD"),
            ordinal = 0,
            slice = @Slice(
                    from = @At(value = "FIELD", target = "Lnet/irisshaders/iris/pipeline/IrisRenderingPipeline;isMainBound:Z", opcode = Opcodes.PUTFIELD)
            )
    )
    private boolean irisAdditions$rerunSetup(boolean changed) {
        int changeCount = RealtimePacks.of(pack.getShaderPackOptions()).changeCount();

        if (changed || changeCount != irisAdditions$setupChangeCount) {
            irisAdditions$setupChangeCount = changeCount;
            return true;
        }

        return false;
    }

    // Iris before 26.3 does not push custom uniforms to setup programs
    @WrapOperation(
            method = {"<init>", "beginLevelRendering"},
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/gl/program/ComputeProgram;use()V")
    )
    private void irisAdditions$pushRealtimeToSetup(ComputeProgram program, Operation<Void> original) {
        original.call(program);

        if (!RealtimePacks.of(pack.getShaderPackOptions()).isEmpty()) {
            customUniforms.push(program);
        }
    }
}
*///?}
