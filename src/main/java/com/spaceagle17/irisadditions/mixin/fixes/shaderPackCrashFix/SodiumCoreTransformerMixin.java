package com.spaceagle17.irisadditions.mixin.fixes.shaderPackCrashFix;

//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import io.github.douira.glsl_transformer.ast.node.Identifier;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.node.declaration.TypeAndInitDeclaration;
import io.github.douira.glsl_transformer.ast.node.external_declaration.DeclarationExternalDeclaration;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.SodiumParameters;
import net.irisshaders.iris.pipeline.transform.transformer.SodiumCoreTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a2cd5db1f
@Mixin(value = SodiumCoreTransformer.class, remap = false)
public abstract class SodiumCoreTransformerMixin {
    @Inject(method = "transform", at = @At("HEAD"))
    private static void irisAdditions$useInjectedLightCoord(ASTParser t, TranslationUnit tree, Root root,
                                                            SodiumParameters parameters, CallbackInfo ci) {
        if (!Fixes.SHADER_PACK_CRASH.isEnabled() || parameters.type != PatchShaderType.VERTEX) return;

        for (Identifier id : new ArrayList<>(root.identifierIndex.get("vaUV2"))) {
            TypeAndInitDeclaration initDeclaration = (TypeAndInitDeclaration) id.getAncestor(
                    2, 0, TypeAndInitDeclaration.class::isInstance);
            if (initDeclaration == null) continue;
            DeclarationExternalDeclaration declaration = (DeclarationExternalDeclaration) initDeclaration.getAncestor(
                    1, 0, DeclarationExternalDeclaration.class::isInstance);
            if (declaration == null) continue;
            declaration.detachAndDelete();
            initDeclaration.detachAndDelete();
            id.detachAndDelete();
        }
        root.rename("vaUV2", "_vert_tex_light_coord");
    }
}
*///?}
