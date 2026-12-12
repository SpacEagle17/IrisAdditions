package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.realtime.RealtimeScreen;
import net.irisshaders.iris.gui.element.widget.AbstractElementWidget;
import net.irisshaders.iris.gui.screen.ShaderPackScreen;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/^import net.minecraft.client.gui.GuiGraphics;
^///?}
import net.minecraft.client.gui.screens.Screen;
//? if >=1.21.9 {
import net.minecraft.client.input.MouseButtonEvent;
//?}
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPackScreen.class, remap = false)
public abstract class ShaderPackScreenMixin extends Screen implements RealtimeScreen {
    @Unique
    private Runnable irisAdditions$mouseReleaseAction;

    @Unique
    private AbstractElementWidget<?> irisAdditions$draggedButton;

    private ShaderPackScreenMixin(Component title) {
        super(title);
    }

    // only render dragged button from realtime settings, everything else is hidden
    //? if >=26.1 {
    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void irisAdditions$renderOnlyDraggedButton(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY,
                                                       float delta, CallbackInfo ci) {
        if (irisAdditions$draggedButton != null) {
            irisAdditions$draggedButton.render(guiGraphics, mouseX, mouseY, delta, false);
            ci.cancel();
        }
    }
    //?} else {
    /^@Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", at = @At("HEAD"), cancellable = true, remap = true)
    private void irisAdditions$renderOnlyDraggedButton(GuiGraphics guiGraphics, int mouseX, int mouseY,
                                                       float delta, CallbackInfo ci) {
        if (irisAdditions$draggedButton != null) {
            irisAdditions$draggedButton.render(guiGraphics, mouseX, mouseY, delta, false);
            ci.cancel();
        }
    }
    ^///?}

    // remove the darkening background
    //? if >=26.1 {
    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float delta) {
        if (irisAdditions$draggedButton == null) {
            super.extractBackground(guiGraphics, mouseX, mouseY, delta);
        }
    }
    //?} else if >=1.21.6 {
    /^@Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        if (irisAdditions$draggedButton == null) {
            super.renderBackground(guiGraphics, mouseX, mouseY, delta);
        }
    }
    ^///?}

    //? if >=1.21.9 {
    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        boolean released = super.mouseReleased(event);
        irisAdditions$afterMouseRelease();
        return released;
    }
    //?} else {
    /^@Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean released = super.mouseReleased(mouseX, mouseY, button);
        irisAdditions$afterMouseRelease();
        return released;
    }
    ^///?}

    @Unique
    private void irisAdditions$afterMouseRelease() {
        irisAdditions$draggedButton = null;

        if (irisAdditions$mouseReleaseAction != null) {
            Runnable action = irisAdditions$mouseReleaseAction;
            irisAdditions$mouseReleaseAction = null;
            action.run();
        }
    }

    @Override
    public void irisAdditions$setDraggedButton(AbstractElementWidget<?> widget) {
        irisAdditions$draggedButton = widget;
    }

    @Override
    public boolean irisAdditions$isDraggingRealtimeSlider() {
        return irisAdditions$draggedButton != null;
    }

    @Override
    public void irisAdditions$runOnNextMouseRelease(Runnable action) {
        irisAdditions$mouseReleaseAction = action;
    }
}
*///?}
