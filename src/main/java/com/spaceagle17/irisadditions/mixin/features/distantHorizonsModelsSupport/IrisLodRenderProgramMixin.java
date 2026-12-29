package com.spaceagle17.irisadditions.mixin.features.distantHorizonsModelsSupport;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.distanthorizons.DHModelProgram;
import net.irisshaders.iris.compat.dh.IrisLodRenderProgram;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL30C;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/e2e55d6c004afa29d3504b47102dd7a3d361dc72
@Mixin(value = IrisLodRenderProgram.class, remap = false)
public abstract class IrisLodRenderProgramMixin implements DHModelProgram {
    @Shadow
    @Final
    private int id;

    @Unique
    private boolean irisAdditions$readsModelData;

    @Unique
    private boolean irisAdditions$drawsModels;

    // The locations Distant Horizons uses, which only apply when set before linking
    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL32;glLinkProgram(I)V"))
    private void irisAdditions$bindModelData(int program, Operation<Void> original) {
        GL20C.glBindAttribLocation(program, 3, "irisOffsetData");
        GL20C.glBindAttribLocation(program, 4, "irisUvNormal");
        original.call(program);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void irisAdditions$findModelData(CallbackInfo ci) {
        irisAdditions$readsModelData = GL20C.glGetAttribLocation(id, "irisOffsetData") != -1;
        // Newer versions of Distant Horizons have the models in their new format instead
        boolean newFormat = GL20C.glGetUniformLocation(id, "uQuadRecords") != -1;
        irisAdditions$drawsModels = (irisAdditions$readsModelData || newFormat) && GL20C.glGetUniformLocation(id, "dhBlockAtlas") != -1;
    }

    @Inject(method = "fillUniformData", at = @At("TAIL"))
    private void irisAdditions$prepareModelData(CallbackInfo ci) {
        if (irisAdditions$readsModelData) {
            // The old vertex format has no model data, which the shader then has to read as zeros
            GL30C.glVertexAttribI4ui(3, 0, 0, 0, 0);
            GL30C.glVertexAttribI4ui(4, 0, 0, 0, 0);
        }

        if (irisAdditions$drawsModels) GL11C.glEnable(GL11C.GL_CULL_FACE);
    }

    @Override
    public boolean irisAdditions$drawsModels() {
        return irisAdditions$drawsModels;
    }
}
*///?}
