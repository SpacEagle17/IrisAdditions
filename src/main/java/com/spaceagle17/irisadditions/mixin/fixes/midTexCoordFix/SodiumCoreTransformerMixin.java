package com.spaceagle17.irisadditions.mixin.fixes.midTexCoordFix;

//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.SodiumParameters;
import net.irisshaders.iris.pipeline.transform.transformer.SodiumCoreTransformer;
import net.irisshaders.iris.pipeline.transform.transformer.SodiumTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/25e3bc179
@Mixin(value = SodiumCoreTransformer.class, remap = false)
public abstract class SodiumCoreTransformerMixin {
    // The terrain format stores mc_midTexCoord unnormalized, only the compatibility profile path scales it
    @Inject(method = "transform", at = @At("HEAD"))
    private static void irisAdditions$scaleMidTexCoord(ASTParser t, TranslationUnit tree, Root root,
                                                       SodiumParameters parameters, CallbackInfo ci) {
        if (!Fixes.MID_TEX_COORD.isEnabled() || parameters.type != PatchShaderType.VERTEX) return;

        SodiumTransformer.replaceMidTexCoord(t, tree, root, 1.0f / 32768.0f);
    }
}
*///?}
