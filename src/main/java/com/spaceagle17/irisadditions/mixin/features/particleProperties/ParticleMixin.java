package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.spaceagle17.irisadditions.particles.ParticleExtension;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(Particle.class)
public abstract class ParticleMixin implements ParticleExtension {
    @Unique
    private int irisAdditions$particleId;

    @Override
    public int irisAdditions$getParticleId() {
        return irisAdditions$particleId;
    }

    @Override
    public void irisAdditions$setParticleId(int id) {
        irisAdditions$particleId = id;
    }
}
