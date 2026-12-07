package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.shaderpack.preprocessor.PropertiesPreprocessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.Objects;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = PropertiesPreprocessor.class, remap = false)
public abstract class PropertiesPreprocessorMixin {
    @ModifyReturnValue(method = "getStringValues", at = @At("RETURN"))
    private static Map<String, String> irisAdditions$useSourceValues(Map<String, String> stringValues) {
        RealtimeSettings realtime = RealtimePacks.ACTIVE.get();
        stringValues.replaceAll((name, value) -> Objects.requireNonNullElse(realtime.sourceValue(name), value));
        return stringValues;
    }
}
*///?}
