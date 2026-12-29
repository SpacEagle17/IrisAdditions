package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.pipeline.transform.TransformPatcher;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

// Iris reuses patched shaders by their source. After a settings change some programs would keep reading the old
// vertex format while others, such as the ones which check our defines, read the new one
@Mixin(value = TransformPatcher.class, remap = false)
public abstract class TransformPatcherMixin {
    @Shadow
    @Final
    private static Map<?, ?> cache;

    @Unique
    private static String irisAdditions$patchedWith;

    @Inject(method = {"patchDHTerrain", "patchDHGeneric"}, at = @At("HEAD"))
    private static void irisAdditions$dropOutdatedShaders(CallbackInfoReturnable<?> cir) {
        String settings = "" + Features.DISTANT_HORIZONS_TEXTURES.isEnabled() + Features.DISTANT_HORIZONS_MODELS.isEnabled()
                + Features.DISTANT_HORIZONS_BLOCK_IDS.isEnabled();
        if (irisAdditions$patchedWith != null && !irisAdditions$patchedWith.equals(settings)) cache.clear();
        irisAdditions$patchedWith = settings;
    }
}
*///?}
