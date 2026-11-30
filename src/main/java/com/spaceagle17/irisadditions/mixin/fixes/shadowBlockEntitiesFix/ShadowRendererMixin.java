package com.spaceagle17.irisadditions.mixin.fixes.shadowBlockEntitiesFix;

//? if >=1.21 <1.21.2 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import net.irisshaders.iris.shadows.ShadowRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Adapted from Iris by Jackrin (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3403
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShadowRenderer.class, remap = false)
public abstract class ShadowRendererMixin {
    // Ask Sodium for the block entities of the shadow render lists the same way
    // newer mc version branches call SodiumWorldRenderer#extractBlockEntities.
    @Inject(method = "renderBlockEntities", at = @At("HEAD"))
    private void irisAdditions$addSodiumBlockEntities(CallbackInfoReturnable<Integer> cir) {
        // Not empty if Iris already added them itself
        if (Fixes.SHADOW_BLOCK_ENTITIES.isEnabled() && ShadowRenderer.visibleBlockEntities.isEmpty()) {
            SodiumWorldRenderer.instance().iterateVisibleBlockEntities(ShadowRenderer.visibleBlockEntities::add);
        }
    }

    @ModifyVariable(method = "renderBlockEntities", at = @At("HEAD"), argsOnly = true, name = "hasEntityFrustum")
    private boolean irisAdditions$skipBoxCuller(boolean hasEntityFrustum) {
        return !Fixes.SHADOW_BLOCK_ENTITIES.isEnabled() && hasEntityFrustum;
    }
}
*///?}
