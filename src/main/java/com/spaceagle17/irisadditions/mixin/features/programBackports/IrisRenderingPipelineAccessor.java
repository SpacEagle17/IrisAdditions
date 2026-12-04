package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.programs.ProgramFallbackResolver;
import net.irisshaders.iris.shadows.ShadowRenderTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public interface IrisRenderingPipelineAccessor {
    @Accessor("resolver")
    ProgramFallbackResolver irisAdditions$getResolver();

    @Accessor("shadowRenderTargets")
    ShadowRenderTargets irisAdditions$getShadowRenderTargets();
}
*///?}
