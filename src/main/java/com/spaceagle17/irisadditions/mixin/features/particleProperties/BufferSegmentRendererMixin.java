package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.5 <1.21.9 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.batchedentityrendering.impl.BufferSegment;
import net.irisshaders.batchedentityrendering.impl.BufferSegmentRenderer;
import org.spongepowered.asm.mixin.Mixin;

// Iris draws its batched buffers itself, without RenderType.draw
@Mixin(value = BufferSegmentRenderer.class, remap = false)
public abstract class BufferSegmentRendererMixin {
    @WrapMethod(method = "drawInner")
    private void irisAdditions$drawAsBuilt(RenderPipeline pipeline, RenderPass pass, BufferSegment segment, Operation<Void> original) {
        ParticleFormat.drawAsBuilt(segment.meshData().drawState().format(), () -> original.call(pipeline, pass, segment));
    }
}
*///?}
