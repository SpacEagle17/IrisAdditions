package com.spaceagle17.irisadditions.mixin.uniforms.isAdjustingRealtimeSetting;

//? if >=26.3 {
import com.spaceagle17.irisadditions.uniforms.AdjustingRealtimeSettingUniform;
import net.irisshaders.iris.shaderpack.option.RealtimeSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// https://github.com/IrisShaders/Iris/pull/3536
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = RealtimeSettings.class, remap = false)
public abstract class RealtimeSettingsMixin {
    @Inject(method = "set", at = @At("RETURN"))
    private void irisAdditions$markChanged(String name, String value, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) AdjustingRealtimeSettingUniform.setChanged(true);
    }

    // Loading the values goes through set() as well
    @Inject(method = "create", at = @At("RETURN"))
    private static void irisAdditions$resetAfterLoading(CallbackInfoReturnable<RealtimeSettings> cir) {
        AdjustingRealtimeSettingUniform.setChanged(false);
    }
}
//?}
