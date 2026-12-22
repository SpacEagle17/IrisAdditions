package com.spaceagle17.irisadditions.mixin.fixes.staleItemIdFix;

//? if <1.21.2 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.uniforms.CapturedRenderingState;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;

// Indium cancels render for modded item models, which skips the reset Iris does at its RETURN
@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @WrapMethod(method = "render")
    private void irisAdditions$resetItemId(ItemStack stack, ItemDisplayContext context, boolean leftHand, PoseStack poseStack,
                                           MultiBufferSource buffer, int light, int overlay, BakedModel model, Operation<Void> original) {
        int blockEntity = CapturedRenderingState.INSTANCE.getCurrentRenderedBlockEntity();
        original.call(stack, context, leftHand, poseStack, buffer, light, overlay, model);
        if (Fixes.STALE_ITEM_ID.isEnabled()) {
            CapturedRenderingState.INSTANCE.setCurrentRenderedItem(0);
            CapturedRenderingState.INSTANCE.setCurrentBlockEntity(blockEntity);
        }
    }
}
*///?}
