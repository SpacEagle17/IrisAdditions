package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderKey.class, remap = false)
public abstract class ShaderKeyMixin {
    @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true)
    private static VertexFormat irisAdditions$extendParticleKeys(VertexFormat format) {
        return DefaultVertexFormat.PARTICLE.equals(format) && Features.PARTICLE_PROPERTIES.isEnabled() ? ParticleFormat.PARTICLE : format;
    }
}
