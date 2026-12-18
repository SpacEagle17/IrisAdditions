package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.particles.ParticleExtension;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(targets = "net.minecraft.client.particle.FireworkParticles$SparkParticle")
public abstract class SparkParticleMixin {
    // Trail sparks skip ParticleEngine#makeParticle, so they take the ID of the spark that spawned them.
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V"))
    private void irisAdditions$copyParticleId(ParticleEngine engine, Particle trail, Operation<Void> original) {
        ((ParticleExtension) trail).irisAdditions$setParticleId(((ParticleExtension) (Object) this).irisAdditions$getParticleId());
        original.call(engine, trail);
    }
}
