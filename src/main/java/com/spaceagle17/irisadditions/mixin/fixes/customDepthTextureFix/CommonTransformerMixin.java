package com.spaceagle17.irisadditions.mixin.fixes.customDepthTextureFix;

//? if >=26.2 <26.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.fixes.TextureOverrides;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.pipeline.transform.transformer.CommonTransformer;
import net.irisshaders.iris.shaderpack.texture.TextureStage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashSet;
import java.util.Set;

// https://github.com/IrisShaders/Iris/commit/f9854483542fa2c002b0f8016a227345c8674494
@Mixin(value = CommonTransformer.class, remap = false)
public abstract class CommonTransformerMixin {
    // Iris leaves depth textures alone which it does not know, so hide the custom ones under another name
    @WrapOperation(method = "transformDepth", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/pipeline/transform/transformer/DepthTransformer;transform(Lio/github/douira/glsl_transformer/ast/transform/ASTParser;Lio/github/douira/glsl_transformer/ast/node/TranslationUnit;Lio/github/douira/glsl_transformer/ast/query/Root;Lnet/irisshaders/iris/pipeline/transform/PatchShaderType;ZZ)V"))
    private static void irisAdditions$keepCustomTextures(ASTParser t, TranslationUnit tree, Root root, PatchShaderType type,
                                                         boolean shadow, boolean zZeroToOne, Operation<Void> original,
                                                         @Local(argsOnly = true) Parameters parameters) {
        Set<String> textureOverrides = new HashSet<>(((TextureOverrides) parameters).irisAdditions$textureOverrides());
        if (parameters.getTextureStage() != TextureStage.GBUFFERS_AND_SHADOW
                && (textureOverrides.contains("depthtex0") || textureOverrides.contains("gdepthtex"))) {
            textureOverrides.add("depthtex0");
            textureOverrides.add("gdepthtex");
        }
        textureOverrides.forEach(name -> root.rename(name, "irisAdditions_custom_" + name));
        original.call(t, tree, root, type, shadow, zZeroToOne);
        textureOverrides.forEach(name -> root.rename("irisAdditions_custom_" + name, name));
    }
}
*///?}
