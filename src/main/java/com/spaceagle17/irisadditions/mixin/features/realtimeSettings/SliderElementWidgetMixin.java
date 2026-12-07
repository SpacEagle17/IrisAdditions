package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.realtime.RealtimeScreen;
import com.spaceagle17.irisadditions.realtime.RealtimeWidget;
import net.irisshaders.iris.gui.element.widget.SliderElementWidget;
import net.irisshaders.iris.gui.element.widget.StringElementWidget;
import net.irisshaders.iris.shaderpack.option.menu.OptionMenuStringOptionElement;
import net.minecraft.client.Minecraft;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = SliderElementWidget.class, remap = false)
public abstract class SliderElementWidgetMixin extends StringElementWidget {
    @Shadow
    private boolean mouseDown;

    private SliderElementWidgetMixin(OptionMenuStringOptionElement element) {
        super(element);
    }

    @Shadow
    private void onReleased() {}

    @ModifyExpressionValue(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;isFocused()Z",
                    ordinal = 0,
                    remap = true
            )
    )
    private boolean irisAdditions$keepSliderWhileDragging(boolean focused) {
        return focused || Features.REALTIME_SETTINGS.isEnabled() && irisAdditions$isDragging();
    }

    // The second call is the one for the mouse leaving the slider
    @WrapWithCondition(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;onReleased()V",
                    ordinal = 1
            )
    )
    private boolean irisAdditions$keepDragging(SliderElementWidget widget) {
        return !Features.REALTIME_SETTINGS.isEnabled();
    }

    @Inject(
            //? if >=1.21.9 {
            method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z",
            //?} else {
            /^method = "mouseClicked(DDI)Z",
            ^///?}
            at = @At(
                    value = "FIELD",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;mouseDown:Z",
                    opcode = Opcodes.PUTFIELD,
                    shift = At.Shift.AFTER,
                    remap = false
            ),
            remap = true
    )
    private void irisAdditions$startDrag(CallbackInfoReturnable<Boolean> cir) {
        if (!Features.REALTIME_SETTINGS.isEnabled()) return;

        RealtimeScreen realtimeScreen = (RealtimeScreen) screen;
        if (((RealtimeWidget) this).irisAdditions$isRealtime() && Minecraft.getInstance().level != null) {
            realtimeScreen.irisAdditions$setDraggedButton(this);
        }
        realtimeScreen.irisAdditions$runOnNextMouseRelease(() -> {
            if (irisAdditions$isDragging()) {
                onReleased();
            }
        });
    }

    @Inject(
            method = "whileDragging",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;updateLabels()V",
                    shift = At.Shift.AFTER
            )
    )
    private void irisAdditions$applyWhileDragging(CallbackInfo ci) {
        ((RealtimeWidget) this).irisAdditions$applyRealtime(false);
    }

    @Inject(
            //? if >=1.21.9 {
            method = "keyPressed(Lnet/minecraft/client/input/KeyEvent;)Z",
            //?} else {
            /^method = "keyPressed(III)Z",
            ^///?}
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;updateLabels()V",
                    shift = At.Shift.AFTER,
                    remap = false
            ),
            remap = true
    )
    private void irisAdditions$applyWithArrowKeys(CallbackInfoReturnable<Boolean> cir) {
        ((RealtimeWidget) this).irisAdditions$applyRealtime(false);
    }

    // https://github.com/IrisShaders/Iris/commit/acebce7b997c844bb3ea2ce1c471d355a97ff358
    @WrapWithCondition(
            //? if >=1.21.9 {
            method = "mouseReleased(Lnet/minecraft/client/input/MouseButtonEvent;)Z",
            //?} else {
            /^method = "mouseReleased(DDI)Z",
            ^///?}
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/gui/element/widget/SliderElementWidget;onReleased()V",
                    remap = false
            ),
            remap = true
    )
    private boolean irisAdditions$onlyReleaseWhenDragging(SliderElementWidget widget) {
        return !Features.REALTIME_SETTINGS.isEnabled() || irisAdditions$isDragging();
    }

    @Unique
    private boolean irisAdditions$isDragging() {
        return mouseDown && !usedKeyboard;
    }
}
*///?}
