package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if forge {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.features.FeatureFlags;
import net.irisshaders.iris.gl.blending.BlendModeOverride;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.shaderpack.programs.ProgramSource;
import net.irisshaders.iris.shaderpack.properties.ShaderProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
// Oculus reads a fixed list of programs, so this one is read next to it
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ProgramSet.class, remap = false)
public abstract class ProgramSetMixin {
    @Unique
    private ProgramSource irisAdditions$lightning;

    @Shadow
    private static ProgramSource readProgramSource(AbsolutePackPath directory, Function<AbsolutePackPath, String> sourceProvider,
                                                   String program, ProgramSet programSet, ShaderProperties properties,
                                                   BlendModeOverride defaultBlendModeOverride, boolean readTesselation) {
        throw new AssertionError();
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/programs/ProgramSet;locateDirectives()V"))
    private void irisAdditions$readLightning(ProgramSet programSet, Operation<Void> original, @Local(argsOnly = true) AbsolutePackPath directory,
                                             @Local(argsOnly = true) Function<AbsolutePackPath, String> sourceProvider,
                                             @Local(argsOnly = true) ShaderProperties properties, @Local(argsOnly = true) ShaderPack pack) {
        if (Features.PROGRAM_BACKPORTS.isEnabled()) {
            irisAdditions$lightning = readProgramSource(directory, sourceProvider, "gbuffers_lightning", programSet, properties, null,
                    pack.hasFeature(FeatureFlags.TESSELLATION_SHADERS));
        }
        original.call(programSet);
    }

    @Inject(method = "locateDirectives", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/shaderpack/properties/PackDirectives;acceptDirectivesFrom"))
    private void irisAdditions$addDirectives(CallbackInfo ci, @Local(ordinal = 0) List<ProgramSource> programs) {
        if (irisAdditions$lightning != null) programs.add(0, irisAdditions$lightning);
    }

    @ModifyReturnValue(method = "get", at = @At("RETURN"))
    private Optional<ProgramSource> irisAdditions$getLightning(Optional<ProgramSource> original, ProgramId programId) {
        return irisAdditions$lightning != null && programId.name().equals("Lightning") ? irisAdditions$lightning.requireValid() : original;
    }
}
*///?}
