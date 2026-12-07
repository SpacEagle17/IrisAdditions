package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.gui.element.ShaderPackOptionList;
import net.irisshaders.iris.gui.element.widget.AbstractElementWidget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// https://github.com/IrisShaders/Iris/commit/acebce7b997c844bb3ea2ce1c471d355a97ff358
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPackOptionList.class, remap = false)
public abstract class ShaderPackOptionListMixin {
    @Shadow
    @Final
    private List<AbstractElementWidget<?>> elementWidgets;

    @Inject(method = "rebuild", at = @At("HEAD"))
    private void irisAdditions$forgetOldWidgets(CallbackInfo ci) {
        if (Features.REALTIME_SETTINGS.isEnabled()) {
            elementWidgets.clear();
        }
    }
}
*///?}
