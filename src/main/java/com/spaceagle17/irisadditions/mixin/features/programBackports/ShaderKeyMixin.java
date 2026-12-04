package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.programs.ShadowVariants;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.shaderpack.loading.ProgramGroup;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderKey.class, remap = false)
public abstract class ShaderKeyMixin {
    @Shadow
    public abstract ProgramId getProgram();

    @ModifyReturnValue(method = "getProgram", at = @At("RETURN"))
    private ProgramId irisAdditions$useBackportedProgram(ProgramId original) {
        if (!Features.PROGRAM_BACKPORTS.isEnabled()) return original;
        if (ShadowVariants.buildingBlock) return ProgramId.valueOf("ShadowBlock");

        return switch (((ShaderKey) (Object) this).name()) {
            case "SHADOW_TERRAIN_CUTOUT" -> ProgramId.ShadowCutout;
            case "SHADOW_ENTITIES_CUTOUT", "SHADOW_LIGHTNING", "SHADOW_BEACON_BEAM", "SHADOW_TEXT", "SHADOW_TEXT_BG",
                 "SHADOW_TEXT_INTENSITY" -> ProgramId.valueOf("ShadowEntities");
            case "LIGHTNING" -> ProgramId.valueOf("Lightning");
            default -> original;
        };
    }

    @ModifyReturnValue(method = "getName", at = @At("RETURN"))
    private String irisAdditions$nameShadowBlock(String original) {
        return ShadowVariants.buildingBlock ? "shadow_block" : original;
    }

    @ModifyReturnValue(method = "isShadow", at = @At("RETURN"))
    private boolean irisAdditions$isShadow(boolean original) {
        return original || Features.PROGRAM_BACKPORTS.isEnabled() && getProgram().getGroup() == ProgramGroup.Shadow;
    }
}
*///?}
