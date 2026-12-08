package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import net.irisshaders.iris.pipeline.SodiumTerrainPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = SodiumTerrainPipeline.class, remap = false)
public interface SodiumTerrainPipelineAccessor {
    @Accessor("parent")
    WorldRenderingPipeline irisAdditions$getParent();
}
*///?}
