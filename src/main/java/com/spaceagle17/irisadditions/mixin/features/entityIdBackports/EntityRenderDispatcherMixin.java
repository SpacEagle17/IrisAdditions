package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/b38c5c1fce48bc94aa2a9f34587ed6f8df0fc6b6
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    // After Iris set the ID of the entity type
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private void irisAdditions$currentPlayerId(Entity entity, double x, double y, double z, float yaw, float tickDelta,
                                               PoseStack poseStack, MultiBufferSource bufferSource, int light,
                                               CallbackInfo ci) {
        if (entity instanceof Player && Minecraft.getInstance().getCameraEntity() == entity) {
            ShaderEntityIds.CURRENT_PLAYER.setIfListed();
        }
    }
}
*///?}
