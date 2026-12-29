package com.spaceagle17.irisadditions.distanthorizons;

//? if <=26.2 {
/*import com.mojang.blaze3d.platform.NativeImage;
import com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport.SpriteContentsAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.joml.Vector3f;

// The dhWaterAverageColor uniform of https://github.com/IrisShaders/Iris/pull/3577
public final class DHWaterColor {
    private static TextureAtlasSprite waterSprite;
    private static Vector3f waterAverageColor;

    private DHWaterColor() {}

    public static Vector3f getWaterAverageColor() {
        //? if <1.21 {
        /^var id = new net.minecraft.resources.ResourceLocation("block/water_still");
        ^///?} elif <1.21.11 {
        /^var id = net.minecraft.resources.ResourceLocation.withDefaultNamespace("block/water_still");
        ^///?} else {
        var id = net.minecraft.resources.Identifier.withDefaultNamespace("block/water_still");
        //?}
        //? if <1.21.9 {
        /^TextureAtlasSprite sprite = Minecraft.getInstance().getModelManager().getAtlas(TextureAtlas.LOCATION_BLOCKS).getSprite(id);
        ^///?} else {
        TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager()
                .getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(id);
        //?}
        if (sprite != waterSprite) {
            waterSprite = sprite;
            waterAverageColor = getAverageColor(sprite.contents());
        }
        return waterAverageColor;
    }

    private static Vector3f getAverageColor(SpriteContents sprite) {
        NativeImage image = ((SpriteContentsAccessor) sprite).irisAdditions$getOriginalImage();
        Vector3f sum = new Vector3f();
        int visiblePixels = 0;
        for (int y = 0; y < sprite.height(); y++) {
            for (int x = 0; x < sprite.width(); x++) {
                //? if <1.21.2 {
                /^int color = image.getPixelRGBA(x, y); // ABGR, the name is the byte order in memory
                int red = color & 0xFF, blue = color >> 16 & 0xFF;
                ^///?} else {
                int color = image.getPixel(x, y); // ARGB
                int red = color >> 16 & 0xFF, blue = color & 0xFF;
                //?}
                if (color >>> 24 != 0) {
                    sum.add(red / 255f, (color >> 8 & 0xFF) / 255f, blue / 255f);
                    visiblePixels++;
                }
            }
        }
        return sum.div(Math.max(visiblePixels, 1));
    }
}
*///?}
