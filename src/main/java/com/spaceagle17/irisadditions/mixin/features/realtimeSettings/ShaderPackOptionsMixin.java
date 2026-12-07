package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.realtime.RealtimeHolder;
import com.spaceagle17.irisadditions.realtime.RealtimePacks;
import com.spaceagle17.irisadditions.realtime.RealtimeSettings;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import net.irisshaders.iris.shaderpack.include.IncludeGraph;
import net.irisshaders.iris.shaderpack.option.OptionSet;
import net.irisshaders.iris.shaderpack.option.ShaderPackOptions;
import net.irisshaders.iris.shaderpack.option.values.MutableOptionValues;
import net.irisshaders.iris.shaderpack.option.values.OptionValues;
import net.irisshaders.iris.shaderpack.transform.line.LineTransform;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Function;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPackOptions.class, remap = false)
public abstract class ShaderPackOptionsMixin implements RealtimeHolder {
    @Shadow
    @Final
    private OptionSet optionSet;

    @Shadow
    @Final
    private OptionValues optionValues;

    @Unique
    private RealtimeSettings irisAdditions$realtimeSettings;

    @WrapOperation(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/irisshaders/iris/shaderpack/include/IncludeGraph;map(Ljava/util/function/Function;)Lnet/irisshaders/iris/shaderpack/include/IncludeGraph;"
            )
    )
    private IncludeGraph irisAdditions$writeRealtimeOptions(
            IncludeGraph graph, Function<AbsolutePackPath, LineTransform> transform, Operation<IncludeGraph> original) {
        RealtimePacks.PackFiles files = RealtimePacks.LOADING.get();
        if (files == null) return original.call(graph, transform);

        irisAdditions$realtimeSettings = RealtimeSettings.create(files.realtimeProperties(), optionSet, graph,
                files.shadersProperties(), (MutableOptionValues) optionValues);
        return RealtimePacks.during(RealtimePacks.ACTIVE, irisAdditions$realtimeSettings,
                () -> original.call(graph, transform));
    }

    @Override
    public RealtimeSettings irisAdditions$getRealtimeSettings() {
        return irisAdditions$realtimeSettings == null ? RealtimeSettings.NONE : irisAdditions$realtimeSettings;
    }
}
*///?}
