package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
//? if <26.2 {
/*import com.mojang.blaze3d.vertex.VertexFormatElement;
*///?}
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(BufferBuilder.class)
public abstract class BufferBuilderMixin {
    //? if >=26.2 {
    @Shadow
    private long vertexPointer;
    //?}
    //? if >=1.21.1 {
    @Shadow
    @Final
    private VertexFormat format;
    //?} else {
    /*@Shadow
    private VertexFormat format;
    *///?}

    //? if >=26.2 {
    @ModifyVariable(method = "<init>", at = @At(value = "INVOKE", target = ParticleTargets.VERTEX_FORMAT + "contains(Ljava/lang/String;)Z"), argsOnly = true)
    //?} else if >=1.21.1 {
    /*@ModifyVariable(method = "<init>", at = @At(value = "FIELD", target = "Lcom/mojang/blaze3d/vertex/VertexFormatElement;POSITION:Lcom/mojang/blaze3d/vertex/VertexFormatElement;", ordinal = 0), argsOnly = true)
    *///?} else {
    /*@ModifyVariable(method = "begin", at = @At("HEAD"), argsOnly = true)
    *///?}
    private VertexFormat irisAdditions$extendParticleFormat(VertexFormat format) {
        return DefaultVertexFormat.PARTICLE.equals(format) && ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }

    //? if >=1.21.1 <26.2 {
    /*@Shadow
    private int elementsToFill;

    @Shadow
    protected abstract long beginElement(VertexFormatElement element);

    *///?} else if <1.21.1 {
    /*@Shadow
    private VertexFormatElement currentElement;

    @Shadow
    public abstract void putShort(int offset, short value);

    @Shadow
    public abstract void nextElement();

    *///?}
    //? if >=1.21.1 {
    @Inject(method = "addVertex(FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;", at = @At("RETURN"))
    private void irisAdditions$writeParticleId(float x, float y, float z, CallbackInfoReturnable<VertexConsumer> cir) {
        //? if >=26.2 {
        if (this.format == ParticleFormat.PARTICLE && this.vertexPointer != -1L) {
            MemoryUtil.memPutInt(this.vertexPointer + ParticleFormat.OFFSET, ParticleIds.getCurrent());
        }
        //?} else {
        /*// Vanilla refuses to end a vertex while an element of the format is unfilled
        if ((this.elementsToFill & ParticleFormat.ELEMENT.mask()) != 0) {
            MemoryUtil.memPutInt(this.beginElement(ParticleFormat.ELEMENT), ParticleIds.getCurrent());
        }
        *///?}
    }
    //?} else {
    /*// The ID is the last element, so it is next when the vertex ends
    @Inject(method = "endVertex", at = @At("HEAD"))
    private void irisAdditions$writeParticleId(CallbackInfo ci) {
        if (this.format == ParticleFormat.PARTICLE && this.currentElement == ParticleFormat.ELEMENT) {
            int id = ParticleIds.getCurrent();
            this.putShort(0, (short) id);
            this.putShort(2, (short) (id >>> 16));
            this.nextElement();
        }
    }
    *///?}
}
