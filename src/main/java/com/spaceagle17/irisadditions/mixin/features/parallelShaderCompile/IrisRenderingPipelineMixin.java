package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if <1.21.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.iris.ParallelShaderCompile;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.programs.ShaderMap;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;
import java.util.function.Function;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin {
    @Shadow
    @Final
    private Set<ShaderInstance> loadedShaders;

    @WrapOperation(method = "<init>", at = @At(value = "NEW", target = "net/irisshaders/iris/pipeline/programs/ShaderMap"))
    private ShaderMap irisAdditions$warmShaders(Function<ShaderKey, ShaderInstance> factory, Operation<ShaderMap> original) {
        ParallelShaderCompile.warm(factory, loadedShaders);
        return original.call(factory);
    }
}
*///?}
