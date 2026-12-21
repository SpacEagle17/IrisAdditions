package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.6 {
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
//?}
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
//? if >=1.21.6 {
import org.spongepowered.asm.mixin.Unique;
//?}
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BufferBuilder.class)
public abstract class BufferBuilderMixin {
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
    //? if >=1.21.6 {
    private VertexFormat irisAdditions$extendParticleFormat(VertexFormat format, @Local(argsOnly = true) ByteBufferBuilder buffer) {
        return DefaultVertexFormat.PARTICLE.equals(format) && ParticleFormat.shouldExtend() && !irisAdditions$isExactlySized(buffer) ? ParticleFormat.PARTICLE : format;
    }

    // A buffer which cannot grow was sized for the vanilla format, so the extra element would overflow it
    @Unique
    private static boolean irisAdditions$isExactlySized(ByteBufferBuilder buffer) {
        ByteBufferBuilderAccessor accessor = (ByteBufferBuilderAccessor) buffer;
        return accessor.irisAdditions$getCapacity() == accessor.irisAdditions$getMaxCapacity();
    }
    //?} else {
    /*private VertexFormat irisAdditions$extendParticleFormat(VertexFormat format) {
        return DefaultVertexFormat.PARTICLE.equals(format) && ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }
    *///?}

    //? if >=1.21.1 <26.2 {
    /*@Shadow
    protected abstract long beginElement(VertexFormatElement element);

    *///?} else if <1.21.1 {
    /*@Shadow
    private VertexFormatElement currentElement;

    @Shadow
    public abstract void putShort(int offset, short value);

    @Shadow
    public abstract void nextElement();

    @Shadow
    private int renderedBufferPointer;

    @Shadow
    private int nextElementByte;

    @Shadow
    private int vertices;

    *///?}
    //? if >=1.21.1 {
    // Every vertex starts here, also those of mods which write the rest of it straight into the buffer
    @Inject(method = "beginVertex", at = @At("RETURN"))
    private void irisAdditions$writeParticleId(CallbackInfoReturnable<Long> cir) {
        if (this.format == ParticleFormat.PARTICLE) {
            MemoryUtil.memPutInt(cir.getReturnValueJ() + ParticleFormat.OFFSET, ParticleIds.getCurrent());
        }
    }
    //?}
    //? if >=1.21.1 <26.2 {
    /*// Vanilla refuses to end a vertex while an element of the format is unfilled
    @Inject(method = "addVertex(FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;", at = @At("RETURN"))
    private void irisAdditions$markParticleIdFilled(float x, float y, float z, CallbackInfoReturnable<VertexConsumer> cir) {
        this.beginElement(ParticleFormat.ELEMENT);
    }
    *///?} else if <1.21.1 {
    /*// The ID is the last element, so it is next when the vertex ends
    @Inject(method = "endVertex", at = @At("HEAD"))
    private void irisAdditions$writeParticleId(CallbackInfo ci) {
        if (this.format != ParticleFormat.PARTICLE) {
            return;
        }
        // Mods can write the vanilla size straight into the buffer which would break things...
        boolean raw = this.currentElement != ParticleFormat.ELEMENT
                && this.nextElementByte - this.renderedBufferPointer - this.vertices * this.format.getVertexSize() == ParticleFormat.OFFSET;
        if (raw || this.currentElement == ParticleFormat.ELEMENT) {
            int id = ParticleIds.getCurrent();
            this.putShort(0, (short) id);
            this.putShort(2, (short) (id >>> 16));
            if (raw) {
                this.nextElementByte += ParticleFormat.ELEMENT.getByteSize();
            } else {
                this.nextElement();
            }
        }
    }
    *///?}
}
