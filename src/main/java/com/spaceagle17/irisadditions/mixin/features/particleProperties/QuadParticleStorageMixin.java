package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.9 {
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(targets = ParticleTargets.QUAD_STATE_CLASS + "$Storage")
public abstract class QuadParticleStorageMixin {
    @Shadow
    private int capacity;
    @Shadow
    private int currentParticleIndex;
    @Unique
    private int[] irisAdditions$particleIds;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void irisAdditions$allocate(CallbackInfo ci) {
        irisAdditions$particleIds = new int[capacity];
    }

    @Inject(method = "grow", at = @At("TAIL"))
    private void irisAdditions$grow(CallbackInfo ci) {
        irisAdditions$particleIds = Arrays.copyOf(irisAdditions$particleIds, capacity);
    }

    @Inject(method = "add", at = @At("TAIL"))
    private void irisAdditions$storeParticleId(CallbackInfo ci) {
        irisAdditions$particleIds[currentParticleIndex - 1] = ParticleIds.getCurrent();
    }

    @Inject(method = "forEachParticle", at = @At(value = "INVOKE", target = "L" + ParticleTargets.QUAD_STATE + "$ParticleConsumer;consume(FFFFFFFFFFFFII)V"))
    private void irisAdditions$restoreParticleId(CallbackInfo ci, @Local(ordinal = 0) int index) {
        ParticleIds.setCurrent(irisAdditions$particleIds[index]);
    }

    @Inject(method = "forEachParticle", at = @At("RETURN"))
    private void irisAdditions$resetParticleId(CallbackInfo ci) {
        ParticleIds.setCurrent(0);
    }
}
//?}
