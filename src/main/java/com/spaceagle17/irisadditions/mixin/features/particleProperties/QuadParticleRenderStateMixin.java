package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.9 <26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// The buffer is sized from the format, so it has to be swapped before the builder is made
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(targets = ParticleTargets.QUAD_STATE_CLASS)
public abstract class QuadParticleRenderStateMixin {
    @ModifyExpressionValue(method = "prepare", at = @At(value = "FIELD", target = "Lcom/mojang/blaze3d/vertex/DefaultVertexFormat;PARTICLE:Lcom/mojang/blaze3d/vertex/VertexFormat;"))
    private VertexFormat irisAdditions$extendFormat(VertexFormat format) {
        return ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }
}
*///?}
