package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.5 <26.2 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.MeshData;
import com.spaceagle17.irisadditions.particles.ParticleFormat;
import com.spaceagle17.irisadditions.particles.ParticleTargets;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = ParticleTargets.RENDER_TYPE_CLASS)
public abstract class RenderTypeMixin {
    @WrapMethod(method = "draw")
    private void irisAdditions$drawAsBuilt(MeshData mesh, Operation<Void> original) {
        ParticleFormat.drawAsBuilt(mesh.drawState().format(), () -> original.call(mesh));
    }
}
*///?}
