package com.spaceagle17.irisadditions.mixin.fixes.dhTextureOutlineFix;

//? if >=26.1 {
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.pipeline.transform.transformer.DHTerrainTransformer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// https://github.com/IrisShaders/Iris/pull/3607
// Iris 1.11 needs all three replacements. Iris 1.12+ will only use the first, other 2 no-op
@Mixin(value = DHTerrainTransformer.class, remap = false)
public abstract class DHTerrainTransformerMixin {
    @ModifyArg(method = "transform", at = @At(value = "INVOKE", target = "parseAndInjectNodes"))
    private static String[] irisAdditions$fixTextureOutlines(String[] sources) {
        if (!Fixes.DH_TEXTURE_OUTLINE.isEnabled()) return sources;

        for (int i = 0; i < sources.length; i++) {
            sources[i] = sources[i]
                    // wrapping here breaks mip maps at block edges
                    .replace("fract(iris_vBlockPos)", "iris_vBlockPos")
                    .replace("(tileOrigin + dh_blockFaceUv() * 16.0)", "(tileOrigin + fract(dh_blockFaceUv()) * 16.0)")
                    .replace("texture(dhBlockAtlas, uv)", "textureGrad(dhBlockAtlas, uv, "
                            + "dFdx(dh_blockFaceUv()) * 16.0 / vec2(atlasSize), dFdy(dh_blockFaceUv()) * 16.0 / vec2(atlasSize))");
        }
        return sources;
    }
}
//?}
