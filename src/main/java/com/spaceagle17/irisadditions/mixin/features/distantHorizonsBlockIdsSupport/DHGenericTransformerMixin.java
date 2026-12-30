package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTInjectionPoint;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.gl.shader.ShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.pipeline.transform.transformer.DHGenericTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by LarveyOfficial (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3577
// Clouds and other generic objects are no blocks, but shaders may share code with the terrain
@Mixin(value = DHGenericTransformer.class, remap = false)
public abstract class DHGenericTransformerMixin {
    @Inject(method = "transform", at = @At("TAIL"))
    private static void irisAdditions$addBlockFallbacks(ASTParser t, TranslationUnit tree, Root root,
                                                        Parameters parameters, CallbackInfo ci) {
        root.replaceReferenceExpressions(t, "dhRenderPass", "-1");
        root.replaceReferenceExpressions(t, "dhDetailLevel", "-1");
        if (!DHNewVertexFormat.isUsed()) return;
        if (parameters.type.glShaderType != ShaderType.VERTEX) return;

        tree.parseAndInjectNodes(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                "int dhBlockId = -1;",
                "vec2 dhModelUv = vec2(0.0);",
                "bool dhIsBlockModel = false;");
    }
}
*///?}
