package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import net.irisshaders.iris.shaderpack.preprocessor.JcppProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = JcppProcessor.class, remap = false)
public abstract class JcppProcessorMixin {
    @ModifyExpressionValue(
            method = "glslPreprocessSource",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/shaderpack/preprocessor/GlslCollectingListener;collectLines()Ljava/lang/String;"
            )
    )
    private static String irisAdditions$declareRealtimeUniforms(String collectedLines, @Local StringBuilder source) {
        return collectedLines + RealtimePacks.ACTIVE.get().declarationsFor(source);
    }
}
*///?}
