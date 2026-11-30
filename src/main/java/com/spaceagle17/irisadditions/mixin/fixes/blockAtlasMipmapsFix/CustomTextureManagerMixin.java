package com.spaceagle17.irisadditions.mixin.fixes.blockAtlasMipmapsFix;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.platform.GlStateManager;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import com.spaceagle17.irisadditions.mixin.uniforms.TextureStateAccessor;
import net.irisshaders.iris.mixin.GlStateManagerAccessor;
import net.irisshaders.iris.pipeline.CustomTextureManager;
import net.irisshaders.iris.texture.pbr.PBRAtlasTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.lwjgl.opengl.GL46C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/9899fb9ba454c6141f96b919cdd6ecd770fff713
// https://github.com/IrisShaders/Iris/commit/7a8175eca4ff67a963a16bcef2ba0996a3846aad
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = CustomTextureManager.class, remap = false)
public abstract class CustomTextureManagerMixin {
    @ModifyExpressionValue(
            method = {"lambda$createCustomTexture$5", "lambda$createCustomTexture$6"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/texture/TextureManager;getTexture(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/texture/AbstractTexture;",
                    remap = true
            )
    )
    private static AbstractTexture irisAdditions$enableAtlasMipmaps(AbstractTexture texture) {
        if (Fixes.BLOCK_ATLAS_MIPMAPS.isEnabled()
                && (texture instanceof TextureAtlas || texture instanceof PBRAtlasTexture)) {
            int unit = GlStateManagerAccessor.getActiveTexture();
            Object[] textures = GlStateManagerAccessor.getTEXTURES();
            int binding = ((TextureStateAccessor) textures[unit]).irisAdditions$getBinding();
            texture.setFilter(false, Minecraft.getInstance().options.mipmapLevels().get() > 0);
            GlStateManager._activeTexture(GL46C.GL_TEXTURE0 + unit);
            GlStateManager._bindTexture(binding);
        }
        return texture;
    }
}
*///?}
