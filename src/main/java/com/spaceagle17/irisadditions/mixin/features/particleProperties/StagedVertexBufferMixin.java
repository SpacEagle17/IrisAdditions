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

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(StagedVertexBuffer.class)
public abstract class StagedVertexBufferMixin {
    // The draw has to use the same format as the builder, which BufferBuilderMixin extends for particles.
    @ModifyVariable(method = "appendDraw(" + ParticleTargets.VERTEX_FORMAT + ParticleTargets.TOPOLOGY + "Lcom/mojang/blaze3d/vertex/VertexSorting;)Lnet/minecraft/client/renderer/StagedVertexBuffer$Draw;", at = @At("HEAD"), argsOnly = true)
    private VertexFormat irisAdditions$extendParticleFormat(VertexFormat format) {
        return DefaultVertexFormat.PARTICLE.equals(format) && ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }
}
//?}
