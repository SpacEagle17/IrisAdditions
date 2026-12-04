package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.irisshaders.iris.gl.blending.BlendModeOverride;
import net.irisshaders.iris.shaderpack.loading.ProgramGroup;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ProgramId.class, remap = false)
public abstract class ProgramIdMixin {
    @Invoker("<init>")
    private static ProgramId irisAdditions$create(String enumName, int ordinal, ProgramGroup group, String name, ProgramId fallback, BlendModeOverride blend) {
        throw new AssertionError();
    }

    // Also while the setting is off, as the enum is only built once
    @ModifyReturnValue(method = "$values", at = @At("RETURN"))
    private static ProgramId[] irisAdditions$addPrograms(ProgramId[] original) {
        List<ProgramId> programs = new ArrayList<>(Arrays.asList(original));
        irisAdditions$add(programs, "ShadowWater", ProgramGroup.Shadow, "water", ProgramId.Shadow, BlendModeOverride.OFF);
        irisAdditions$add(programs, "ShadowEntities", ProgramGroup.Shadow, "entities", ProgramId.Shadow, BlendModeOverride.OFF);
        irisAdditions$add(programs, "ShadowBlock", ProgramGroup.Shadow, "block", ProgramId.Shadow, BlendModeOverride.OFF);
        irisAdditions$add(programs, "Lightning", ProgramGroup.Gbuffers, "lightning", ProgramId.Entities, null);
        return programs.toArray(new ProgramId[0]);
    }

    // Some versions have some of them already
    @Unique
    private static void irisAdditions$add(List<ProgramId> programs, String enumName, ProgramGroup group, String name,
                                          ProgramId fallback, BlendModeOverride blend) {
        if (programs.stream().noneMatch(program -> program.name().equals(enumName))) {
            programs.add(irisAdditions$create(enumName, programs.size(), group, name, fallback, blend));
        }
    }
}
*///?}
