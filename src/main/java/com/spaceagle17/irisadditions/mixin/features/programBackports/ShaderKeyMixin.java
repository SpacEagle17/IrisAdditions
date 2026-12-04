package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if forge {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderKey.class, remap = false)
public abstract class ShaderKeyMixin {
    @ModifyReturnValue(method = "getProgram", at = @At("RETURN"))
    private ProgramId irisAdditions$useLightningProgram(ProgramId original) {
        return (Object) this == ShaderKey.LIGHTNING && Features.PROGRAM_BACKPORTS.isEnabled() ? ProgramId.valueOf("Lightning") : original;
    }
}
*///?}
