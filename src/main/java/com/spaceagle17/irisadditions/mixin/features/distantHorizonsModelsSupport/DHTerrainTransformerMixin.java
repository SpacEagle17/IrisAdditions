package com.spaceagle17.irisadditions.mixin.features.distantHorizonsModelsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHUtils;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTInjectionPoint;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.gl.shader.ShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.pipeline.transform.transformer.DHTerrainTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/e2e55d6c004afa29d3504b47102dd7a3d361dc72
// https://github.com/IrisShaders/Iris/commit/6244c84e2afaac5d321dcc0ede3793a2e37f61fb
// https://github.com/IrisShaders/Iris/commit/40ce065d3791c50ba14cafcab99ffa84a14da720
// Applied after the texture mixin, whose dh_sampleTexture() this extends
@Mixin(value = DHTerrainTransformer.class, remap = false, priority = 1100)
public abstract class DHTerrainTransformerMixin {
    @Inject(method = "transform", at = @At("TAIL"))
    private static void irisAdditions$addBlockModels(ASTParser t, TranslationUnit tree, Root root,
                                                     Parameters parameters, CallbackInfo ci) {
        // Not behind the models setting, without the new format all of this reads zeros
        if (!Features.DISTANT_HORIZONS_TEXTURES.isEnabled() && !Features.DISTANT_HORIZONS_TEXTURES.isAlreadyIncluded()) return;

        // Newer versions of Distant Horizons only have models in the new format. Nothing is added without it,
        // as Iris fails to compile outputs which nothing writes
        if (DHNewVertexFormat.isSupportedByDH() && !DHNewVertexFormat.isUsed()) return;

        if (parameters.type.glShaderType == ShaderType.VERTEX) {
            tree.parseAndInjectNodes(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                    "out vec2 iris_ModelUv;",
                    "flat out uint iris_UsesModelUv;");
            // The new format is read by distantHorizonsBlockIdsSupport, which fills the outputs
            if (DHNewVertexFormat.isUsed()) return;

            tree.parseAndInjectNodes(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                    "in uvec4 irisOffsetData;",
                    "in uvec4 irisUvNormal;",
                    DHUtils.DECODE_NORMAL);
            tree.appendFunctionBody("_vert_init", t.parseStatements(root,
                    "vec3 irisAdditions_offset = vec3(irisOffsetData.xyz) / 256.0;",
                    "if ((irisOffsetData.w & 1u) != 0u) { irisAdditions_offset -= vec3(greaterThan(vPosition.xyz, uvec3(32767u))) * 65536.0; }",
                    "_vert_position += irisAdditions_offset;",
                    "if ((irisOffsetData.w & 1u) != 0u && mirco == 0u) { _vert_normal = iris_decodeDhNormal(irisUvNormal.zw); }",
                    "iris_vBlockPos = vec3(vPosition.xyz) + irisAdditions_offset;",
                    "iris_ModelUv = vec2(irisUvNormal.xy) / 255.0;",
                    "iris_UsesModelUv = irisOffsetData.w & 1u;"));
        } else if (parameters.type.glShaderType == ShaderType.FRAGMENT) {
            tree.parseAndInjectNodes(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                    "in vec2 iris_ModelUv;",
                    "flat in uint iris_UsesModelUv;");
            tree.prependFunctionBody("dh_sampleTexture", t.parseStatement(root, """
                    if (iris_UsesModelUv != 0u) {
                        ivec2 atlasSize = textureSize(dhBlockAtlas, 0);
                        vec2 tileOrigin = vec2(float(iris_TexId.x % 256u), float(iris_TexId.x / 256u)) * 16.0;
                        vec2 faceUv = min(iris_ModelUv, vec2(0.999));
                        vec2 tileScale = 16.0 / vec2(atlasSize);
                        vec2 uv = tileOrigin / vec2(atlasSize) + fract(faceUv) * tileScale;
                        vec4 tile = textureGrad(dhBlockAtlas, uv, dFdx(faceUv) * tileScale, dFdy(faceUv) * tileScale);
                        if (dh_hasTexture() && texelFetch(dhBlockAtlas, ivec2(tileOrigin + faceUv * 16.0), 0).a == 0.0) {
                            discard;
                        }
                        return tile;
                    }"""));
        }
    }
}
*///?}
