package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.9 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.particles.ParticleExtension;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.QuadParticleGroup;
import net.minecraft.client.particle.SingleQuadParticle;
//? if >=26.1 {
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
//?} else {
/*import net.minecraft.client.renderer.state.QuadParticleRenderState;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(QuadParticleGroup.class)
public abstract class QuadParticleGroupMixin {
    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/SingleQuadParticle;extract(L" + ParticleTargets.QUAD_STATE + ";Lnet/minecraft/client/Camera;F)V"))
    private void irisAdditions$passParticleId(SingleQuadParticle particle, QuadParticleRenderState state, Camera camera, float partialTick,
                                              Operation<Void> original) {
        ParticleIds.setCurrent(((ParticleExtension) particle).irisAdditions$getParticleId());
        original.call(particle, state, camera, partialTick);
        ParticleIds.setCurrent(0);
    }
}
//?}
