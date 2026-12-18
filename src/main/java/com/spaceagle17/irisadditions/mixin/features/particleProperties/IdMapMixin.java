package com.spaceagle17.irisadditions.mixin.features.particleProperties;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.particles.ParticleIds;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import net.irisshaders.iris.helpers.StringPair;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.irisshaders.iris.shaderpack.option.ShaderPackOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
//? if >=1.21.1 {
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?}

import java.nio.file.Path;
import java.util.Optional;
import java.util.Properties;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IdMap.class, remap = false)
public abstract class IdMapMixin {
    @Shadow
    private static Object2IntMap<NamespacedId> parseIdMap(Properties properties, String keyPrefix, String fileName) {
        throw new AssertionError();
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/IdMap;loadProperties(Ljava/nio/file/Path;Ljava/lang/String;Lnet/irisshaders/iris/shaderpack/option/ShaderPackOptions;Ljava/lang/Iterable;)Ljava/util/Optional;"))
    private Optional<Properties> irisAdditions$loadParticleIds(Path shaderPath, String name, ShaderPackOptions options,
                                                               Iterable<StringPair> defines, Operation<Optional<Properties>> original) {
        if ("entity.properties".equals(name)) {
            ParticleIds.load(original.call(shaderPath, "particle.properties", options, defines)
                    .<Object2IntMap<NamespacedId>>map(properties -> parseIdMap(properties, "particle.", "particle.properties"))
                    .orElse(Object2IntMaps.emptyMap()));
        }
        return original.call(shaderPath, name, options, defines);
    }

    //? if >=1.21.1 {
    // Iris before 1.12.5 does not know particle.N lines and calls each one a missing backslash
    @Inject(method = "warnMissingBackslashInPropertiesFile", at = @At("HEAD"), cancellable = true)
    private static void irisAdditions$skipParticleWarning(String processedSource, String propertiesFileName, CallbackInfo ci) {
        if ("particle.properties".equals(propertiesFileName)) {
            ci.cancel();
        }
    }
    //?}
}
