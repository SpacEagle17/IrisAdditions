package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/0ea74e473c740fc8949142d0ce5a662da2a6e4f2
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "renderNameTag", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getNameTagOffsetY()F"))
    private void irisAdditions$beginNameTagId(CallbackInfo ci) {
        ShaderEntityIds.NAME_TAG.begin();
    }

    @Inject(method = "renderNameTag", at = @At("RETURN"))
    private void irisAdditions$endNameTagId(CallbackInfo ci) {
        ShaderEntityIds.NAME_TAG.end();
    }
}
*///?}
