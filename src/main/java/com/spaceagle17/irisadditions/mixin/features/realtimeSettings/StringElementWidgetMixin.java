package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import com.spaceagle17.irisadditions.realtime.RealtimeWidget;
import net.irisshaders.iris.gui.element.widget.BaseOptionElementWidget;
import net.irisshaders.iris.gui.element.widget.StringElementWidget;
import net.irisshaders.iris.shaderpack.option.StringOption;
import net.irisshaders.iris.shaderpack.option.menu.OptionMenuStringOptionElement;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = StringElementWidget.class, remap = false)
public abstract class StringElementWidgetMixin extends BaseOptionElementWidget<OptionMenuStringOptionElement>
        implements RealtimeWidget {
    @Shadow
    @Final
    protected StringOption option;

    @Shadow
    protected String appliedValue;

    private StringElementWidgetMixin(OptionMenuStringOptionElement element) {
        super(element);
    }

    @Shadow
    public abstract String getValue();

    // Realtime options take effect immediately
    @WrapMethod(method = "queue")
    private void irisAdditions$applyRealtimeOption(Operation<Void> original) {
        if (irisAdditions$applyRealtime(true)) return;

        original.call();
        if (irisAdditions$isRealtime() && isValueModified()) {
            irisAdditions$debugLog("Reloading, as conditions of the pack change with " + option.getName() + " = " + getValue());
            screen.applyChanges();
        }
    }

    @Override
    public boolean irisAdditions$isRealtime() {
        return RealtimePacks.current().isRealtime(option.getName());
    }

    @Override
    public boolean irisAdditions$applyRealtime(boolean save) {
        RealtimeSettings settings = RealtimePacks.current();
        String value = getValue();
        if (!settings.canApplyLive(option.getName(), value)) return false;

        if (settings.set(option.getName(), value)) {
            appliedValue = value;
            if (save) {
                RealtimePacks.save();
                irisAdditions$debugLog("Applied " + option.getName() + " = " + value + " without a reload");
            }
        }
        return true;
    }

    @Unique
    private static void irisAdditions$debugLog(String message) {
        Log.debug("[StringElementWidgetMixin] " + message);
    }
}
*///?}
