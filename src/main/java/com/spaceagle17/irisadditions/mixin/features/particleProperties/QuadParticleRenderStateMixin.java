package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.9 <26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// The buffer is sized from the format, so it has to be swapped before the builder is made
@Mixin(targets = ParticleTargets.QUAD_STATE_CLASS)
public abstract class QuadParticleRenderStateMixin {
    @ModifyExpressionValue(method = "prepare", at = @At(value = "FIELD", target = "Lcom/mojang/blaze3d/vertex/DefaultVertexFormat;PARTICLE:Lcom/mojang/blaze3d/vertex/VertexFormat;"))
    private VertexFormat irisAdditions$extendFormat(VertexFormat format) {
        return ParticleFormat.shouldExtend() ? ParticleFormat.PARTICLE : format;
    }

    @WrapOperation(method = "prepare", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;exactlySized(I)Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;"))
    private ByteBufferBuilder irisAdditions$letGrow(int size, Operation<ByteBufferBuilder> original) {
        return ParticleFormat.shouldExtend() ? new ByteBufferBuilder(size) : original.call(size);
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void irisAdditions$enterVanillaRender(CallbackInfo ci) {
        ParticleFormat.enterVanillaRender();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void irisAdditions$exitVanillaRender(CallbackInfo ci) {
        ParticleFormat.exitVanillaRender();
    }
}
*///?}
