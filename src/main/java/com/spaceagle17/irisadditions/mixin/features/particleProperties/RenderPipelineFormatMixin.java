package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.5 <26.2 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.vertices.ImmediateState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Iris only swaps the formats of its own programs here
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(RenderPipeline.class)
public abstract class RenderPipelineFormatMixin {
    @Inject(method = "getVertexFormat", at = @At("RETURN"), cancellable = true)
    private void irisAdditions$extendParticle(CallbackInfoReturnable<VertexFormat> cir) {
        if (Features.PARTICLE_PROPERTIES.isEnabled() && Iris.isPackInUseQuick() && ImmediateState.renderWithExtendedVertexFormat
            && ImmediateState.isRenderingLevel && DefaultVertexFormat.PARTICLE.equals(cir.getReturnValue())) {
            cir.setReturnValue(ParticleFormat.PARTICLE);
        }
    }
}
*///?}
