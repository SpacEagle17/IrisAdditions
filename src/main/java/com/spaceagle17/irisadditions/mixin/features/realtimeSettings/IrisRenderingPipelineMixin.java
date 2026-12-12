package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.programs.ComputeSource;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import org.apache.commons.lang3.ArrayUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Consumer;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin {
    @Shadow
    @Final
    private ShaderPack pack;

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

    // https://github.com/IrisShaders/Iris/pull/3536
    @Inject(method = "createSetupComputes", at = @At("HEAD"))
    private void irisAdditions$logRealtimeInSetup(CallbackInfoReturnable<?> cir, @Local(argsOnly = true) ComputeSource[] compute) {
        for (ComputeSource source : compute) {
            if (source == null || source.getSource().isEmpty()) continue;

            String realtime = RealtimePacks.of(pack.getShaderPackOptions()).declarationsFor(source.getSource().get());

            if (!realtime.isEmpty()) {
                Log.irisLogger.error(source.getName() + ".csh can not use realtime settings, remove these from it or from realtime.properties:");
                realtime.lines().forEach(line -> Log.irisLogger.error("Setting: " + line.split("settingsUniform_")[1].replace(";", "")));
            }
        }
    }
}
*///?}
