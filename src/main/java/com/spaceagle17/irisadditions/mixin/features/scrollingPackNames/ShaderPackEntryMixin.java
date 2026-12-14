package com.spaceagle17.irisadditions.mixin.features.scrollingPackNames;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.gui.element.ShaderPackSelectionList;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

// Iris checks the width of the name in bold but cuts it by its plain width, which can add "..." to a complete name
@Mixin(value = ShaderPackSelectionList.ShaderPackEntry.class, remap = false)
public abstract class ShaderPackEntryMixin {
    //? if >=26.4 {
    /*private static final String RENDER = "extractContent(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Z)V";
    private static final String DRAW_NAME = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;centeredText(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V";
    *///?} else if >=26.1 {
    private static final String RENDER = "extractContent(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIZF)V";
    private static final String DRAW_NAME = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;centeredText(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V";
    //?} else if >=1.21.9 {
    /*private static final String RENDER = "renderContent(Lnet/minecraft/client/gui/GuiGraphics;IIZF)V";
    private static final String DRAW_NAME = "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V";
    *///?} else {
    /*private static final String RENDER = "render(Lnet/minecraft/client/gui/GuiGraphics;IIIIIIIZF)V";
    private static final String DRAW_NAME = "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V";
    *///?}

    @Shadow
    @Final
    private ShaderPackSelectionList list;

    // Stops Iris from cutting the name, without touching the variable which Iris Shader Folder changes
    @ModifyExpressionValue(
            method = RENDER,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Font;width(Lnet/minecraft/network/chat/FormattedText;)I",
                    remap = true
            ),
            remap = true
    )
    private int irisAdditions$keepFullName(int width) {
        return Features.SCROLLING_PACK_NAMES.isEnabled() ? 0 : width;
    }

    @WrapOperation(method = RENDER, at = @At(value = "INVOKE", target = DRAW_NAME, remap = true), remap = true)
    private void irisAdditions$scrollLongName(
            //? if >=26.1 {
            GuiGraphicsExtractor guiGraphics,
            //?} else {
            /*GuiGraphics guiGraphics,
            *///?}
            Font font, Component text, int centerX, int y, int color, Operation<Void> original) {
        int available = list.getRowWidth() - 8;
        int overflow = font.width(text) - available;
        if (overflow <= 0 || !Features.SCROLLING_PACK_NAMES.isEnabled()) {
            original.call(guiGraphics, font, text, centerX, y, color);
            return;
        }

        // Same movement as the long button labels of Minecraft
        double period = Math.max(overflow * 0.5, 3.0);
        double wave = Math.cos(Math.PI * 2 * (System.nanoTime() / 1.0e9) / period);
        int offset = (int) ((Math.sin(Math.PI / 2 * wave) / 2 + 0.5) * overflow);

        int left = centerX - available / 2;
        guiGraphics.enableScissor(left, y - 1, left + available, y + 10);
        //? if >=26.1 {
        guiGraphics.text(font, text, left - offset, y, color);
        //?} else {
        /*guiGraphics.drawString(font, text, left - offset, y, color);
        *///?}
        guiGraphics.disableScissor();
    }
}
