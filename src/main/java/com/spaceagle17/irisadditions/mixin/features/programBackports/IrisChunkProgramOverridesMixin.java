package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import com.google.common.collect.ImmutableSet;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.programs.ShadowVariants;
import me.jellysquid.mods.sodium.client.gl.shader.GlProgram;
import me.jellysquid.mods.sodium.client.render.chunk.terrain.DefaultTerrainRenderPasses;
import me.jellysquid.mods.sodium.client.render.chunk.terrain.TerrainRenderPass;
import me.jellysquid.mods.sodium.client.render.chunk.vertex.format.ChunkVertexType;
import net.irisshaders.iris.compat.sodium.impl.shader_overrides.IrisChunkProgramOverrides;
import net.irisshaders.iris.compat.sodium.impl.shader_overrides.IrisChunkShaderInterface;
import net.irisshaders.iris.compat.sodium.impl.shader_overrides.IrisTerrainPass;
import net.irisshaders.iris.gl.framebuffer.GlFramebuffer;
import net.irisshaders.iris.pipeline.SodiumTerrainPipeline;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import net.irisshaders.iris.shaderpack.programs.ProgramSource;
import net.irisshaders.iris.shadows.ShadowRenderingState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/e67ca5a310d936406d234289cd791a0be762f5c2
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisChunkProgramOverrides.class, remap = false)
public abstract class IrisChunkProgramOverridesMixin {
    @Unique
    private final Map<SodiumTerrainPipeline, Map<TerrainRenderPass, GlFramebuffer>> irisAdditions$shadowFramebuffers = new HashMap<>();

    @Unique
    private final Map<SodiumTerrainPipeline, GlProgram<IrisChunkShaderInterface>> irisAdditions$shadowWater = new HashMap<>();

    @Shadow
    private SodiumTerrainPipeline getSodiumTerrainPipeline() {
        throw new AssertionError();
    }

    @Shadow
    private GlProgram<IrisChunkShaderInterface> createShader(IrisTerrainPass pass, SodiumTerrainPipeline pipeline, ChunkVertexType vertexType) {
        throw new AssertionError();
    }

    @Inject(method = "deleteShaders", at = @At("HEAD"))
    private void irisAdditions$clearShadowPrograms(CallbackInfo ci) {
        irisAdditions$shadowWater.values().forEach(GlProgram::delete);
        irisAdditions$shadowWater.clear();
        irisAdditions$shadowFramebuffers.clear();
    }

    @SuppressWarnings("UnqualifiedMemberReference")
    @WrapOperation(method = "createShaders", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/compat/sodium/impl/shader_overrides/IrisChunkProgramOverrides;createShader"))
    private GlProgram<IrisChunkShaderInterface> irisAdditions$buildShadowPrograms(IrisChunkProgramOverrides overrides, IrisTerrainPass pass,
                                                                                  SodiumTerrainPipeline pipeline, ChunkVertexType vertexType,
                                                                                  Operation<GlProgram<IrisChunkShaderInterface>> original) {
        if (!Features.PROGRAM_BACKPORTS.isEnabled() || !pass.isShadow()) return original.call(overrides, pass, pipeline, vertexType);

        if (pass == IrisTerrainPass.SHADOW_CUTOUT) {
            return irisAdditions$buildShadowProgram(ProgramId.ShadowCutout, pass.toTerrainPass(), pass, pipeline, vertexType);
        }
        // Iris has no shadow pass for water, so it is built along with solid
        irisAdditions$shadowWater.computeIfAbsent(pipeline, key -> irisAdditions$buildShadowProgram(ProgramId.valueOf("ShadowWater"),
                DefaultTerrainRenderPasses.TRANSLUCENT, pass, key, vertexType));
        return irisAdditions$buildShadowProgram(ProgramId.ShadowSolid, pass.toTerrainPass(), pass, pipeline, vertexType);
    }

    // Creates a framebuffer for the draw buffers of the program, then lets Iris patch and build it in place of shadow
    @Unique
    private GlProgram<IrisChunkShaderInterface> irisAdditions$buildShadowProgram(ProgramId id, TerrainRenderPass terrainPass, IrisTerrainPass pass,
                                                                                 SodiumTerrainPipeline pipeline, ChunkVertexType vertexType) {
        // The pipeline being built for is not always the active one
        IrisRenderingPipelineAccessor iris = (IrisRenderingPipelineAccessor) ((SodiumTerrainPipelineAccessor) pipeline).irisAdditions$getParent();
        Optional<ProgramSource> source = iris.irisAdditions$getResolver().resolve(id);
        source.ifPresent(program -> {
            int[] drawBuffers = program.getDirectives().hasUnknownDrawBuffers() ? new int[]{0, 1} : program.getDirectives().getDrawBuffers();
            irisAdditions$shadowFramebuffers.computeIfAbsent(pipeline, key -> new HashMap<>())
                    .put(terrainPass, iris.irisAdditions$getShadowRenderTargets().createShadowFramebuffer(ImmutableSet.of(), drawBuffers));
        });

        ShadowVariants.terrainSource = source.orElse(null);
        try {
            pipeline.patchShaders(vertexType);
        } finally {
            ShadowVariants.terrainSource = null;
        }
        return createShader(pass, pipeline, vertexType);
    }

    @ModifyReturnValue(method = "getProgramOverride", at = @At("RETURN"))
    private GlProgram<IrisChunkShaderInterface> irisAdditions$useShadowWater(GlProgram<IrisChunkShaderInterface> original,
                                                                             TerrainRenderPass pass, ChunkVertexType vertexType) {
        boolean drawsShadowWater = pass.isReverseOrder() && ShadowRenderingState.areShadowsCurrentlyBeingRendered();
        return drawsShadowWater ? irisAdditions$shadowWater.getOrDefault(getSodiumTerrainPipeline(), original) : original;
    }

    @ModifyExpressionValue(method = "bindFramebuffer", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/pipeline/SodiumTerrainPipeline;getShadowFramebuffer()Lnet/irisshaders/iris/gl/framebuffer/GlFramebuffer;"))
    private GlFramebuffer irisAdditions$useShadowFramebuffer(GlFramebuffer original, @Local(argsOnly = true) TerrainRenderPass pass) {
        return irisAdditions$shadowFramebuffers.getOrDefault(getSodiumTerrainPipeline(), Map.of()).getOrDefault(pass, original);
    }
}
*///?}
