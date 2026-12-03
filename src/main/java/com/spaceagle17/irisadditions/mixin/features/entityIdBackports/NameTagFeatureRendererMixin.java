package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

//? if >=1.21.9 <=1.21.11 {
/*import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import net.minecraft.client.renderer.feature.NameTagFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by Merlin1809 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3057
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(NameTagFeatureRenderer.class)
public abstract class NameTagFeatureRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void irisAdditions$beginNameTagId(CallbackInfo ci) {
        ShaderEntityIds.NAME_TAG.begin();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void irisAdditions$endNameTagId(CallbackInfo ci) {
        ShaderEntityIds.NAME_TAG.end();
    }
}
*///?}
