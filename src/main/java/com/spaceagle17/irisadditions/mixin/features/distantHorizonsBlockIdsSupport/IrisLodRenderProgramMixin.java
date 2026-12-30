package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.google.common.collect.ImmutableSet;
import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormatProgram;
import net.irisshaders.iris.compat.dh.IrisLodRenderProgram;
import org.lwjgl.opengl.GL20C;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

// Adapted from Iris by LarveyOfficial (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3577
// Distant Horizons binds the textures of the new format, the shader only needs to know where
@Mixin(value = IrisLodRenderProgram.class, remap = false)
public abstract class IrisLodRenderProgramMixin implements DHNewVertexFormatProgram {
    @Shadow
    @Final
    private int id;

    @Unique
    private int irisAdditions$quadsSlot;

    @Unique
    private int irisAdditions$modelTableSlot;

    @Unique
    private int irisAdditions$renderPassSlot;

    @Unique
    private int irisAdditions$detailLevelSlot;

    // The units Distant Horizons binds them to, which the samplers of the shader pack must not take
    @ModifyArg(method = "<init>", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/gl/program/ProgramSamplers;builder(ILjava/util/Set;)Lnet/irisshaders/iris/gl/program/ProgramSamplers$Builder;"))
    private Set<Integer> irisAdditions$reserveQuadUnits(Set<Integer> reserved) {
        return ImmutableSet.<Integer>builder().addAll(reserved).add(4, 5).build();
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void irisAdditions$findUniforms(CallbackInfo ci) {
        irisAdditions$quadsSlot = GL20C.glGetUniformLocation(id, "uQuadRecords") + 1;
        irisAdditions$modelTableSlot = GL20C.glGetUniformLocation(id, "uModelQuadTable") + 1;
        irisAdditions$renderPassSlot = GL20C.glGetUniformLocation(id, "dhRenderPass") + 1;
        irisAdditions$detailLevelSlot = GL20C.glGetUniformLocation(id, "dhDetailLevel") + 1;
    }

    @Inject(method = "bind", at = @At("TAIL"))
    private void irisAdditions$setUniforms(CallbackInfo ci) {
        if (irisAdditions$quadsSlot != 0) GL20C.glUniform1i(irisAdditions$quadsSlot - 1, 4);
        if (irisAdditions$modelTableSlot != 0) GL20C.glUniform1i(irisAdditions$modelTableSlot - 1, 5);
        if (irisAdditions$renderPassSlot != 0) GL20C.glUniform1i(irisAdditions$renderPassSlot - 1, DHNewVertexFormat.renderPass);
        if (irisAdditions$detailLevelSlot != 0) GL20C.glUniform1i(irisAdditions$detailLevelSlot - 1, DHNewVertexFormat.detailLevel);
    }

    @Override
    public boolean irisAdditions$readsNewFormat() {
        return irisAdditions$quadsSlot != 0;
    }
}
*///?}
