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
import net.irisshaders.iris.shaderpack.loading.ProgramGroup;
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

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
// https://github.com/IrisShaders/Iris/commit/74aba8ae151b76ec2a5b7de7e9307f13e04d5667
// https://github.com/IrisShaders/Iris/pull/3475
// Oculus reads a fixed list of programs, so these are read next to it
@Mixin(value = ProgramSet.class, remap = false)
public abstract class ProgramSetMixin {
    @Unique
    private final Map<ProgramId, ProgramSource> irisAdditions$programs = new EnumMap<>(ProgramId.class);

    @Shadow
    private static ProgramSource readProgramSource(AbsolutePackPath directory, Function<AbsolutePackPath, String> sourceProvider,
                                                   String program, ProgramSet programSet, ShaderProperties properties,
                                                   BlendModeOverride defaultBlendModeOverride, boolean readTesselation) {
        throw new AssertionError();
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/programs/ProgramSet;locateDirectives()V"))
    private void irisAdditions$readPrograms(ProgramSet programSet, Operation<Void> original, @Local(argsOnly = true) AbsolutePackPath directory,
                                            @Local(argsOnly = true) Function<AbsolutePackPath, String> sourceProvider,
                                            @Local(argsOnly = true) ShaderProperties properties, @Local(argsOnly = true) ShaderPack pack) {
        if (Features.PROGRAM_BACKPORTS.isEnabled()) {
            boolean readTesselation = pack.hasFeature(FeatureFlags.TESSELLATION_SHADERS);
            for (String name : new String[]{"ShadowSolid", "ShadowCutout", "ShadowWater", "ShadowEntities", "ShadowBlock", "Lightning", "DhGeneric", "ShadowBeaconBeam", "ShadowEnergySwirl", "EnergySwirl"}) {
                ProgramId id = ProgramId.valueOf(name);
                BlendModeOverride blend = id.getGroup() == ProgramGroup.Shadow ? BlendModeOverride.OFF : null;
                irisAdditions$programs.put(id, readProgramSource(directory, sourceProvider, id.getSourceName(), programSet, properties, blend, readTesselation));
            }
        }
        original.call(programSet);
    }

    @SuppressWarnings("UnqualifiedMemberReference")
    @Inject(method = "locateDirectives", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/shaderpack/properties/PackDirectives;acceptDirectivesFrom"))
    private void irisAdditions$addDirectives(CallbackInfo ci, @Local(ordinal = 0) List<ProgramSource> programs) {
        programs.addAll(0, irisAdditions$programs.values());
    }

    @ModifyReturnValue(method = "get", at = @At("RETURN"))
    private Optional<ProgramSource> irisAdditions$getProgram(Optional<ProgramSource> original, ProgramId programId) {
        ProgramSource source = irisAdditions$programs.get(programId);
        return source == null ? original : source.requireValid();
    }
}
*///?}
