package com.spaceagle17.irisadditions.mixin.shaderProperties;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.properties.ShaderPropertiesToggles;
import net.irisshaders.iris.shaderpack.properties.ShaderProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Properties;
import java.util.function.BiConsumer;

@Mixin(value = ShaderProperties.class, remap = false)
public abstract class ShaderPropertiesMixin implements ShaderPropertiesToggles.Holder {
    @Unique
    private final ShaderPropertiesToggles irisAdditions$toggles = new ShaderPropertiesToggles();

    // The first loop is the one over the preprocessed file
    @WrapOperation(
            method = "<init>(Ljava/lang/String;Lnet/irisshaders/iris/shaderpack/option/ShaderPackOptions;Ljava/lang/Iterable;)V",
            at = @At(value = "INVOKE", target = "Ljava/util/Properties;forEach(Ljava/util/function/BiConsumer;)V", ordinal = 0)
    )
    private void irisAdditions$readProperties(Properties preprocessed, BiConsumer<Object, Object> parser, Operation<Void> original) {
        original.call(preprocessed, parser.andThen((key, value) ->
                irisAdditions$toggles.read((String) key, (String) value)));
    }

    @Override
    public ShaderPropertiesToggles irisAdditions$getToggles() {
        return irisAdditions$toggles;
    }
}
