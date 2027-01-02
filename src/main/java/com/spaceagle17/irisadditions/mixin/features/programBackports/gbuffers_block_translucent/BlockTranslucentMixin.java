package com.spaceagle17.irisadditions.mixin.features.programBackports.gbuffers_block_translucent;

//? if >=1.21.2 <=1.21.11 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.program.BackportedPrograms;
//? if >=1.21.5 {
import net.irisshaders.iris.pipeline.IrisPipelines;
//?}
import net.irisshaders.iris.pipeline.programs.ShaderKey;
//? if <1.21.5 {
/^import net.minecraft.client.renderer.ShaderManager;
^///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/058d8326852f68420951425eb1946dd32135df4d
// Up to 1.21.4, getTranslucent comes from Iris's own mixin into ShaderManager, so this one needs a higher priority
//? if <1.21.5 {
/^@Mixin(value = ShaderManager.class, priority = 1500)
^///?} else {
@Mixin(value = IrisPipelines.class, remap = false)
//?}
public abstract class BlockTranslucentMixin {
    @ModifyReturnValue(method = "getTranslucent", at = @At("RETURN"), remap = false)
    private static ShaderKey irisAdditions$useBlockTranslucent(ShaderKey original) {
        return BackportedPrograms.INSTANCE.isNeeded("gbuffers_block_translucent") && original == ShaderKey.BLOCK_ENTITY ? ShaderKey.BE_TRANSLUCENT : original;
    }
}
*///?}
