package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.helpers.StringPair;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import net.irisshaders.iris.shaderpack.include.IncludeGraph;
import net.irisshaders.iris.shaderpack.option.ShaderPackOptions;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Function;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPack.class, remap = false)
public abstract class ShaderPackMixin {
    @Shadow
    @Final
    private ShaderPackOptions shaderPackOptions;

    @Shadow
    private static Optional<Properties> loadProperties(Path shaderPath, String name,
                                                       Iterable<StringPair> environmentDefines) {
        throw new AssertionError();
    }

    @Shadow
    private static Optional<String> loadProperties(Path shaderPath, String name) {
        throw new AssertionError();
    }

    // <init>* as a plain <init> only selects the first constructor, which just calls the other one
    @WrapOperation(
            method = "<init>*",
            at = @At(
                    value = "NEW",
                    target = "(Lnet/irisshaders/iris/shaderpack/include/IncludeGraph;Ljava/util/Map;)Lnet/irisshaders/iris/shaderpack/option/ShaderPackOptions;"
            )
    )
    private ShaderPackOptions irisAdditions$loadRealtimeProperties(
            IncludeGraph graph, Map<String, String> changedConfigs, Operation<ShaderPackOptions> original,
            @Local(argsOnly = true) Path root, @Local(argsOnly = true) ImmutableList<StringPair> environmentDefines) {
        Optional<Properties> realtimeProperties = Features.REALTIME_SETTINGS.isEnabled()
                ? loadProperties(root, RealtimeSettings.FILE_NAME, environmentDefines) : Optional.empty();
        if (realtimeProperties.isEmpty()) {
            // Switching back to the last pack with realtime options logs them again
            RealtimeSettings.forgetLoggedOptions();
            return original.call(graph, changedConfigs);
        }

        RealtimePacks.PackFiles files = new RealtimePacks.PackFiles(realtimeProperties.get(),
                loadProperties(root, "shaders.properties").orElse(""));
        return RealtimePacks.during(RealtimePacks.LOADING, files, () -> original.call(graph, changedConfigs));
    }

    @Definition(id = "sourceProvider", field = "Lnet/irisshaders/iris/shaderpack/ShaderPack;sourceProvider:Ljava/util/function/Function;")
    @Expression("this.sourceProvider = @(?)")
    @ModifyExpressionValue(method = "<init>*", at = @At("MIXINEXTRAS:EXPRESSION"))
    private Function<AbsolutePackPath, String> irisAdditions$preprocessWithRealtimeSettings(
            Function<AbsolutePackPath, String> provider) {
        RealtimeSettings settings = RealtimePacks.of(shaderPackOptions);
        if (settings.isEmpty()) {
            return provider;
        }

        return path -> {
            String file = path.getPathString().substring(path.getPathString().lastIndexOf('/') + 1);

            // Voxy declares its uniforms itself, and declarations in front of voxy.json break it
            if (file.startsWith("voxy")) {
                return settings.forVoxy(file, provider.apply(path));
            }

            return RealtimePacks.during(RealtimePacks.ACTIVE, settings, () -> provider.apply(path));
        };
    }
}
*///?}
