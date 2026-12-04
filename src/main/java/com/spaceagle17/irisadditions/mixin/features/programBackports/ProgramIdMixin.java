package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if forge {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.irisshaders.iris.gl.blending.BlendModeOverride;
import net.irisshaders.iris.shaderpack.loading.ProgramGroup;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import org.apache.commons.lang3.ArrayUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Arrays;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ProgramId.class, remap = false)
public abstract class ProgramIdMixin {
    @Invoker("<init>")
    private static ProgramId irisAdditions$create(String enumName, int ordinal, ProgramGroup group, String name, ProgramId fallback, BlendModeOverride blend) {
        throw new AssertionError();
    }

    // Also while the setting is off, as the enum is only built once
    @ModifyReturnValue(method = "$values", at = @At("RETURN"))
    private static ProgramId[] irisAdditions$addLightning(ProgramId[] original) {
        // Skip if already exists
        if (Arrays.stream(original).anyMatch(program -> program.name().equals("Lightning"))) return original;

        return ArrayUtils.add(original, irisAdditions$create("Lightning", original.length, ProgramGroup.Gbuffers, "lightning", ProgramId.Entities, null));
    }
}
*///?}
