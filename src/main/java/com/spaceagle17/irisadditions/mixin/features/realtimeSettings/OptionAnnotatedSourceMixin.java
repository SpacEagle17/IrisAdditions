package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import net.irisshaders.iris.shaderpack.option.OptionAnnotatedSource;
import net.irisshaders.iris.shaderpack.option.StringOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = OptionAnnotatedSource.class, remap = false)
public abstract class OptionAnnotatedSourceMixin {
    // Realtime options read their value from a uniform, so the source does not depend on the chosen value
    @ModifyExpressionValue(
            method = "edit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/shaderpack/option/values/OptionValues;getStringValue(Ljava/lang/String;)Ljava/util/Optional;"
            )
    )
    private Optional<String> irisAdditions$useSourceValue(Optional<String> value, @Local StringOption stringOption) {
        return Optional.ofNullable(RealtimePacks.ACTIVE.get().sourceValue(stringOption.getName())).or(() -> value);
    }
}
*///?}
