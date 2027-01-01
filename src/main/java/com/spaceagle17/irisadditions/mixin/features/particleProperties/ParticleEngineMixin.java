package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if <1.21.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
*///?}
import com.spaceagle17.irisadditions.particles.ParticleExtension;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if >=1.21.5 <1.21.9 {
/*import com.spaceagle17.irisadditions.particles.ParticleFormat;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @Unique
    private static final Object2ObjectMap<ParticleType<?>, NamespacedId> TYPE_IDS = new Object2ObjectOpenHashMap<>();

    @Inject(method = "makeParticle", at = @At("RETURN"))
    private void irisAdditions$setParticleId(ParticleOptions options, double x, double y, double z, double xa, double ya, double za,
                                             CallbackInfoReturnable<Particle> cir) {
        if (!ParticleIds.isActive() || !(cir.getReturnValue() instanceof ParticleExtension particle)) {
            return;
        }

        NamespacedId type = TYPE_IDS.computeIfAbsent(options.getType(), (ParticleType<?> t) -> {
            var key = BuiltInRegistries.PARTICLE_TYPE.getKey(t);
            return key == null ? null : new NamespacedId(key.getNamespace(), key.getPath());
        });
        if (type == null) {
            return;
        }
        particle.irisAdditions$setParticleId(ParticleIds.packed(type, options instanceof BlockParticleOption block ? block.getState() : null));
    }

    //? if >=1.21.5 <1.21.9 {
    /*@Inject(method = ParticleTargets.PARTICLE_RENDER, at = @At("HEAD"))
    private static void irisAdditions$enterVanillaRender(CallbackInfo ci) {
        ParticleFormat.enterVanillaRender();
    }

    @Inject(method = ParticleTargets.PARTICLE_RENDER, at = @At("RETURN"))
    private static void irisAdditions$exitVanillaRender(CallbackInfo ci) {
        ParticleFormat.exitVanillaRender();
    }
    *///?}

    //? if <1.21.9 {
    /*@WrapOperation(method = ParticleTargets.PARTICLE_RENDER, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/Particle;render(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/Camera;F)V"))
    private static void irisAdditions$passParticleId(Particle particle, VertexConsumer consumer, Camera camera, float partialTick,
                                                     Operation<Void> original) {
        ParticleIds.setCurrent(((ParticleExtension) particle).irisAdditions$getParticleId());
        original.call(particle, consumer, camera, partialTick);
        ParticleIds.setCurrent(0);
    }
    *///?}
}
