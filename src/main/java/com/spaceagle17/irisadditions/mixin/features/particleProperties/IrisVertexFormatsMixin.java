package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisVertexFormats.class, remap = false)
public abstract class IrisVertexFormatsMixin {
    @ModifyReturnValue(method = "extend", at = @At("RETURN"))
    private static VertexFormat irisAdditions$extendParticle(VertexFormat extended, RenderPipeline pipeline, VertexFormat format) {
        return DefaultVertexFormat.PARTICLE.equals(format) && Features.PARTICLE_PROPERTIES.isEnabled() ? ParticleFormat.PARTICLE : extended;
    }
}
//?}
