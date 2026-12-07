package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.helpers.StringPair;
import net.irisshaders.iris.shaderpack.option.OrderBackedProperties;
import net.irisshaders.iris.shaderpack.option.ShaderPackOptions;
import net.irisshaders.iris.shaderpack.preprocessor.PropertiesPreprocessor;
import net.irisshaders.iris.shaderpack.properties.ShaderProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.io.IOException;
import java.io.StringReader;
import java.util.Properties;
import java.util.function.BiConsumer;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderProperties.class, remap = false)
public abstract class ShaderPropertiesMixin {
    // https://github.com/IrisShaders/Iris/commit/b125ed3a12ee55f32b8669a2e1561725c6c7bbea
    // Only custom uniforms evaluated at runtime to read realtime settings
    @WrapOperation(
            method = "<init>(Ljava/lang/String;Lnet/irisshaders/iris/shaderpack/option/ShaderPackOptions;Ljava/lang/Iterable;)V",
            at = @At(value = "INVOKE", target = "Ljava/util/Properties;forEach(Ljava/util/function/BiConsumer;)V", ordinal = 0)
    )
    private void irisAdditions$useRealtimeInCustomUniforms(
            Properties preprocessed, BiConsumer<Object, Object> parser, Operation<Void> original,
            @Local(argsOnly = true) String contents, @Local(argsOnly = true) ShaderPackOptions options,
            @Local(argsOnly = true) Iterable<StringPair> environmentDefines) {
        RealtimeSettings settings = RealtimePacks.of(options);
        if (!settings.isEmpty()) {
            Properties realtime = new OrderBackedProperties();
            try {
                realtime.load(new StringReader(RealtimePacks.during(RealtimePacks.ACTIVE, settings,
                        () -> PropertiesPreprocessor.preprocessSource(contents, options, environmentDefines))));
            } catch (IOException e) {
                Log.error("Could not read shaders.properties for the realtime options", e);
            }
            realtime.stringPropertyNames().stream()
                    .filter(key -> key.startsWith("uniform.") || key.startsWith("variable."))
                    .forEach(key -> preprocessed.setProperty(key, realtime.getProperty(key)));
        }
        original.call(preprocessed, parser);
    }
}
*///?}
