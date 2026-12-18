package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=26.2 <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.vertices.ImmediateState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Iris 26.2 only swaps the formats of its own programs here
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(RenderPipeline.class)
public abstract class RenderPipelineMixin {
    @Inject(method = "getVertexFormatBinding", at = @At("RETURN"), cancellable = true)
    private void irisAdditions$extendParticle(CallbackInfoReturnable<VertexFormat> cir) {
        if (irisAdditions$shouldExtend() && DefaultVertexFormat.PARTICLE.equals(cir.getReturnValue())) {
            cir.setReturnValue(ParticleFormat.PARTICLE);
        }
    }

    @Inject(method = "getVertexFormatBindings", at = @At("RETURN"), cancellable = true)
    private void irisAdditions$extendParticles(CallbackInfoReturnable<VertexFormat[]> cir) {
        VertexFormat[] formats = cir.getReturnValue();
        if (irisAdditions$shouldExtend() && formats.length > 0 && DefaultVertexFormat.PARTICLE.equals(formats[0])) {
            VertexFormat[] extended = formats.clone();
            extended[0] = ParticleFormat.PARTICLE;
            cir.setReturnValue(extended);
        }
    }

    @Unique
    private static boolean irisAdditions$shouldExtend() {
        return Features.PARTICLE_PROPERTIES.isEnabled() && Iris.isPackInUseQuick() && ImmediateState.isRenderingLevel;
    }
}
*///?}
