package com.spaceagle17.irisadditions.mixin.features.skyAndWeatherProperties;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.features.FeatureFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/IrisShaders/Iris/commit/d98ef643d650b2ba8bed6a4a21299225158cb423
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = FeatureFlags.class, remap = false)
public abstract class FeatureFlagsMixin {
    @ModifyReturnValue(method = "isInvalid", at = @At("RETURN"))
    private static boolean irisAdditions$allowWeatherFlag(boolean invalid, String name) {
        return invalid && !(Features.SKY_AND_WEATHER_PROPERTIES.isEnabled()
                && "CAN_DISABLE_WEATHER".equalsIgnoreCase(name));
    }
}
*///?}
