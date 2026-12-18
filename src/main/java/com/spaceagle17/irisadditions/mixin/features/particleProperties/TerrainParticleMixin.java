package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.spaceagle17.irisadditions.particles.ParticleExtension;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(TerrainParticle.class)
public abstract class TerrainParticleMixin {
    // Block break and crack particles skip ParticleEngine#makeParticle and the state is not stored, so take it here.
    @Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V", at = @At("TAIL"))
    private void irisAdditions$setBlockParticleId(ClientLevel level, double x, double y, double z, double xa, double ya, double za,
                                                  BlockState state, BlockPos pos, CallbackInfo ci) {
        if (ParticleIds.isActive()) {
            ((ParticleExtension) (Object) this).irisAdditions$setParticleId(ParticleIds.packedBlockParticle(state));
        }
    }
}
