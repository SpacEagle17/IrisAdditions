package com.spaceagle17.irisadditions.mixin.fixes.hideGUIBackgroundFix;

//? if >=1.21.6 {
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.gui.screen.ShaderPackScreen;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPackScreen.class, remap = false)
public abstract class ShaderPackScreenMixin extends Screen {
    @Shadow
    private boolean guiHidden;

    private ShaderPackScreenMixin(Component title) {
        super(title);
    }

    // Only the darkening, the blur already fades out by itself
    //? if >=26.1 {
    @Override
    protected void extractMenuBackground(GuiGraphicsExtractor guiGraphics) {
        if (!guiHidden || !Fixes.HIDE_GUI_BACKGROUND.isEnabled()) {
            super.extractMenuBackground(guiGraphics);
        }
    }
    //?} else {
    /*@Override
    protected void renderMenuBackground(GuiGraphics guiGraphics) {
        if (!guiHidden || !Fixes.HIDE_GUI_BACKGROUND.isEnabled()) {
            super.renderMenuBackground(guiGraphics);
        }
    }
    *///?}
}
//?}
