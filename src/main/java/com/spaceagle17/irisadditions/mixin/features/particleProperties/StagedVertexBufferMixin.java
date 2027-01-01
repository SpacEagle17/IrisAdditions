package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=26.2 {
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import net.minecraft.client.renderer.StagedVertexBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StagedVertexBuffer.class)
public abstract class StagedVertexBufferMixin {
    // The draw has to use the same format as the builder, so both are extended here.
    @ModifyVariable(method = "appendDraw(" + ParticleTargets.VERTEX_FORMAT + ParticleTargets.TOPOLOGY + "Lcom/mojang/blaze3d/vertex/VertexSorting;)Lnet/minecraft/client/renderer/StagedVertexBuffer$Draw;", at = @At("HEAD"), argsOnly = true)
    private VertexFormat irisAdditions$extendParticleFormat(VertexFormat format) {
        return ParticleFormat.isVanillaRender() && DefaultVertexFormat.PARTICLE.equals(format) && ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }
}
//?}
