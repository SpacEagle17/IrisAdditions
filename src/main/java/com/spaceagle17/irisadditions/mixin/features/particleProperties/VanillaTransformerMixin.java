package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.spaceagle17.irisadditions.particles.ParticleAttributeInputs;
import com.spaceagle17.irisadditions.particles.ParticlePatcher;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.irisshaders.iris.pipeline.transform.parameter.VanillaParameters;
import net.irisshaders.iris.pipeline.transform.transformer.VanillaCoreTransformer;
import net.irisshaders.iris.pipeline.transform.transformer.VanillaTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = {VanillaTransformer.class, VanillaCoreTransformer.class}, remap = false)
public abstract class VanillaTransformerMixin {
    @Inject(method = "transform", at = @At("TAIL"))
    private static void irisAdditions$patchParticleEntity(ASTParser t, TranslationUnit tree, Root root, VanillaParameters parameters,
                                                          CallbackInfo ci) {
        if (parameters.type == PatchShaderType.VERTEX && ((ParticleAttributeInputs) parameters.inputs).irisAdditions$isParticle()) {
            ParticlePatcher.patch(t, tree, root);
        }
    }
}
