package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.particles.ParticleAttributeInputs;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import net.irisshaders.iris.gl.state.ShaderAttributeInputs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderAttributeInputs.class, remap = false)
public abstract class ShaderAttributeInputsMixin implements ParticleAttributeInputs {
    @Unique
    private boolean irisAdditions$particle;

    //? if >=1.21.1 {
    @Inject(method = "<init>(" + ParticleTargets.VERTEX_FORMAT + "ZZZZZ)V", at = @At("TAIL"))
    private void irisAdditions$detectParticle(VertexFormat format, boolean fullbright, boolean lines, boolean glint, boolean text,
                                              boolean ie, CallbackInfo ci) {
    //?} else {
    /*@Inject(method = "<init>(" + ParticleTargets.VERTEX_FORMAT + "ZZZZ)V", at = @At("TAIL"))
    private void irisAdditions$detectParticle(VertexFormat format, boolean fullbright, boolean lines, boolean glint, boolean text,
                                              CallbackInfo ci) {
    *///?}
        irisAdditions$particle = ParticleFormat.isParticle(format);
    }

    @ModifyReturnValue(method = "hashCode", at = @At("RETURN"))
    private int irisAdditions$hash(int hash) {
        return 31 * hash + (irisAdditions$particle ? 1231 : 1237);
    }

    @ModifyReturnValue(method = "equals", at = @At("RETURN"))
    private boolean irisAdditions$equals(boolean equal, Object other) {
        return equal && ((ParticleAttributeInputs) other).irisAdditions$isParticle() == irisAdditions$particle;
    }

    @Override
    public boolean irisAdditions$isParticle() {
        return irisAdditions$particle;
    }
}
