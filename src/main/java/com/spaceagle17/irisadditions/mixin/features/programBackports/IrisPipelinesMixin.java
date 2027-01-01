package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if >=1.21.5 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.spaceagle17.irisadditions.programs.EnergySwirlKeys;
import net.irisshaders.iris.pipeline.IrisPipelines;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris (LGPL-3.0), changed for IrisAdditions in 2027. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3475
@Mixin(value = IrisPipelines.class, remap = false)
public abstract class IrisPipelinesMixin {
    @ModifyReturnValue(method = "getPipeline*", at = @At("RETURN"))
    private static ShaderKey irisAdditions$useEnergySwirl(ShaderKey original, @Local(argsOnly = true) RenderPipeline pipeline) {
        return pipeline.getLocation().getPath().contains("energy_swirl") ? EnergySwirlKeys.replace(original) : original;
    }
}
//?}
