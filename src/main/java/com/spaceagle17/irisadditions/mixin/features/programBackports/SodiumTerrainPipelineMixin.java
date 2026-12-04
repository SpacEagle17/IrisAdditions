package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.programs.ShadowVariants;
import net.irisshaders.iris.pipeline.SodiumTerrainPipeline;
import net.irisshaders.iris.shaderpack.programs.ProgramSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
//? if forge {
/^import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
^///?} else {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import net.irisshaders.iris.shaderpack.programs.ProgramFallbackResolver;
//?}

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/e67ca5a310d936406d234289cd791a0be762f5c2
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = SodiumTerrainPipeline.class, remap = false)
public abstract class SodiumTerrainPipelineMixin {
    //? if forge {
    /^@ModifyExpressionValue(method = "patchShaders", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/shaderpack/programs/ProgramSet;getShadow()Ljava/util/Optional;"))
    private Optional<ProgramSource> irisAdditions$useShadowSource(Optional<ProgramSource> original) {
        return ShadowVariants.terrainSource != null ? Optional.of(ShadowVariants.terrainSource) : original;
    }
    ^///?} else {
    @WrapOperation(method = "patchShaders", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/shaderpack/programs/ProgramFallbackResolver;resolve(Lnet/irisshaders/iris/shaderpack/loading/ProgramId;)Ljava/util/Optional;"))
    private Optional<ProgramSource> irisAdditions$useShadowSource(ProgramFallbackResolver resolver, ProgramId id, Operation<Optional<ProgramSource>> original) {
        return id == ProgramId.Shadow && ShadowVariants.terrainSource != null ? Optional.of(ShadowVariants.terrainSource) : original.call(resolver, id);
    }
    //?}
}
*///?}
