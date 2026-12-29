package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.seibel.distanthorizons.api.DhApi;
import com.seibel.distanthorizons.api.enums.rendering.EDhApiTerrainVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHUtils;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTInjectionPoint;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.gl.shader.ShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.pipeline.transform.transformer.DHTerrainTransformer;
import net.irisshaders.iris.shaderpack.preprocessor.JcppProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

// Adapted from Iris by LarveyOfficial (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3577
// Reads the vertices from the new format of Distant Horizons. Applied after the texture and model mixins
@Mixin(value = DHTerrainTransformer.class, remap = false, priority = 1200)
public abstract class DHTerrainTransformerMixin {
    @Inject(method = "transform", at = @At("TAIL"))
    private static void irisAdditions$decodeNewFormat(ASTParser t, TranslationUnit tree, Root root,
                                                     Parameters parameters, CallbackInfo ci) {
        if (!DHNewVertexFormat.isUsed()) return;
        if (parameters.type.glShaderType != ShaderType.VERTEX) return;

        String decodeSource = JcppProcessor.glslPreprocessSource(DhApi.Delayed.renderProxy.getTerrainDecodeShaderSource(
                EDhApiTerrainVertexFormat.INDEXED_POS_TEXTURE_SIZE_COLORS_OFFSET_BLOCK_MATERIAL_META), List.of());
        // A parser of its own, the one of Iris would look for a #version
        TranslationUnit decode = new ASTParser().parseTranslationUnit(root, decodeSource);
        tree.injectNodes(ASTInjectionPoint.BEFORE_FUNCTIONS, List.copyOf(decode.getChildren()));
        tree.parseAndInjectNodes(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                "int dhBlockId;",
                "vec2 dhModelUv;",
                "bool dhIsBlockModel;",
                DHUtils.DECODE_NORMAL);
        List<String> statements = new ArrayList<>(List.of(
                "DhVertex dhVertex = dh_decodeVertex(gl_VertexID);",
                "uint irisAdditions_mirco = (dhVertex.meta & 0xFF00u) >> 8u;",
                "float irisAdditions_mx = (irisAdditions_mirco & 1u) != 0u ? mircoOffset : 0.0;",
                "irisAdditions_mx = (irisAdditions_mirco & 2u) != 0u ? -irisAdditions_mx : irisAdditions_mx;",
                "float irisAdditions_mz = (irisAdditions_mirco & 16u) != 0u ? mircoOffset : 0.0;",
                "irisAdditions_mz = (irisAdditions_mirco & 32u) != 0u ? -irisAdditions_mz : irisAdditions_mz;",
                "uint irisAdditions_lights = dhVertex.meta & 0xFFu;",
                "_vert_position = dhVertex.position + vec3(irisAdditions_mx, 0.0, irisAdditions_mz);",
                "dhIsBlockModel = (dhVertex.flags & DH_MODEL_UV_FLAG) != 0u && irisAdditions_mirco == 0u;",
                "_vert_normal = dhIsBlockModel ? iris_decodeDhNormal(uvec2(dhVertex.packedNormal & 0xFFu, dhVertex.packedNormal >> 8u)) : irisNormals[dhVertex.normalIndex];",
                "dhMaterialId = int(dhVertex.material);",
                "dhBlockId = int(dhVertex.blockId) - 1;",
                "dhModelUv = dhVertex.modelUv;",
                "_vert_tex_light_coord = vec2((float(irisAdditions_lights / 16u) + 0.5) / 16.0, (mod(float(irisAdditions_lights), 16.0) + 0.5) / 16.0);",
                "_vert_color = dhVertex.color;"));
        // Declared by the textures and models mixins, or by Iris itself from 26.1 on
        if (root.identifierIndex.has("iris_vBlockPos")) statements.add("iris_vBlockPos = dhVertex.position;");
        if (root.identifierIndex.has("iris_TexId")) statements.add("iris_TexId = uvec2(dhVertex.textureTileId, dhVertex.normalIndex);");
        if (root.identifierIndex.has("iris_ModelUv")) {
            statements.add("iris_ModelUv = dhVertex.modelUv;");
            statements.add("iris_UsesModelUv = dhVertex.flags & DH_MODEL_UV_FLAG;");
        }
        // What Iris does there reads attributes which this format does not have, the return keeps it from running
        statements.add("return;");
        tree.prependFunctionBody("_vert_init", t.parseStatements(root, statements.toArray(String[]::new)));
    }
}
*///?}
