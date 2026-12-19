package com.spaceagle17.irisadditions.mixin.fixes.customDepthTextureFix;

//? if >=26.2 <26.3 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import com.spaceagle17.irisadditions.fixes.TextureOverrides;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.transform.parameter.Parameters;
import net.irisshaders.iris.shaderpack.texture.TextureStage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;

// https://github.com/IrisShaders/Iris/commit/f9854483542fa2c002b0f8016a227345c8674494
// Part of the transform cache key, or a pack would get the shaders patched for other textures
@Mixin(value = Parameters.class, remap = false)
public abstract class ParametersMixin implements TextureOverrides {
    @Unique
    private Set<String> irisAdditions$overrides;

    @Shadow
    public abstract TextureStage getTextureStage();

    // Not in the constructor, the stage is not set there yet
    @Override
    public Set<String> irisAdditions$textureOverrides() {
        if (irisAdditions$overrides == null) {
            irisAdditions$overrides = !Fixes.CUSTOM_DEPTH_TEXTURE.isEnabled() ? Set.of() : Iris.getCurrentPack()
                    .map(pack -> pack.getCustomTextureDataMap().get(getTextureStage()))
                    .map(textures -> Set.copyOf(textures.keySet()))
                    .orElse(Set.of());
        }
        return irisAdditions$overrides;
    }

    @ModifyReturnValue(method = "hashCode", at = @At("RETURN"))
    private int irisAdditions$hashOverrides(int hash) {
        return 31 * hash + irisAdditions$textureOverrides().hashCode();
    }

    @ModifyReturnValue(method = "equals", at = @At("RETURN"))
    private boolean irisAdditions$compareOverrides(boolean equal, @Local(argsOnly = true) Object other) {
        return equal && irisAdditions$textureOverrides().equals(((TextureOverrides) other).irisAdditions$textureOverrides());
    }
}
*///?}
