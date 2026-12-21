package com.spaceagle17.irisadditions.mixin.fixes.vanillaCloudsFix;

//? if >=1.21 <1.21.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.api.vertex.attributes.common.ColorAttribute;
import net.caffeinemc.mods.sodium.api.vertex.attributes.common.PositionAttribute;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import net.caffeinemc.mods.sodium.api.vertex.format.common.ColorVertex;
import net.caffeinemc.mods.sodium.client.render.immediate.CloudRenderer;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.ShaderRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.GeometryUtils;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// Iris 1.8.14 removed its Sodium cloud patch: https://github.com/IrisShaders/Iris/commit/45fad2f3e
// The normals are added with shaders off too, Sodium's shader ignores them. So a toggle needs no rebuild
@Mixin(CloudRenderer.class)
public abstract class CloudRendererMixin {
    @ModifyArg(method = "rebuildGeometry", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/Tesselator;begin(Lcom/mojang/blaze3d/vertex/VertexFormat$Mode;Lcom/mojang/blaze3d/vertex/VertexFormat;)Lcom/mojang/blaze3d/vertex/BufferBuilder;"), index = 1)
    private static VertexFormat irisAdditions$bufferFormat(VertexFormat format) {
        return IrisVertexFormats.CLOUDS;
    }

    // Sodium 0.8.14 renamed push to sodium$push
    @WrapOperation(method = {"emitCellGeometryFlat", "emitCellGeometryExterior", "emitCellGeometryInterior"},
            at = {@At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/api/vertex/buffer/VertexBufferWriter;push(Lorg/lwjgl/system/MemoryStack;JILcom/mojang/blaze3d/vertex/VertexFormat;)V"),
                    @At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/api/vertex/buffer/VertexBufferWriter;sodium$push(Lorg/lwjgl/system/MemoryStack;JILcom/mojang/blaze3d/vertex/VertexFormat;)V")})
    private static void irisAdditions$addNormals(VertexBufferWriter writer, MemoryStack stack, long vertices, int count,
                                                 VertexFormat format, Operation<Void> original) {
        VertexConsumer buffer = (VertexConsumer) writer;
        Vector3f normal = new Vector3f();
        for (int i = 0; i < count; i++) {
            long vertex = vertices + (long) i * ColorVertex.STRIDE;
            // One normal for each face, from its first three corners
            if (i % 4 == 0) {
                GeometryUtils.normal(irisAdditions$position(vertex), irisAdditions$position(vertex + ColorVertex.STRIDE),
                        irisAdditions$position(vertex + 2L * ColorVertex.STRIDE), normal);
            }
            // The color comes after the 12 bytes of the position
            int color = ColorAttribute.get(vertex + 12);
            buffer.addVertex(irisAdditions$position(vertex))
                    .setColor(ColorABGR.unpackRed(color), ColorABGR.unpackGreen(color), ColorABGR.unpackBlue(color), ColorABGR.unpackAlpha(color))
                    .setNormal(normal.x, normal.y, normal.z);
        }
    }

    @Unique
    private static Vector3f irisAdditions$position(long vertex) {
        return new Vector3f(PositionAttribute.getX(vertex), PositionAttribute.getY(vertex), PositionAttribute.getZ(vertex));
    }

    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;drawWithShader(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V"), index = 2)
    private ShaderInstance irisAdditions$useCloudProgram(ShaderInstance shader) {
        if (Fixes.VANILLA_CLOUDS.isEnabled() && Iris.getPipelineManager().getPipelineNullable() instanceof ShaderRenderingPipeline pipeline) {
            return pipeline.getShaderMap().getShader(ShaderKey.CLOUDS_SODIUM);
        }
        return shader;
    }
}
*///?}
