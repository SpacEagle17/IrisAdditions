package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if >=1.21.2 <1.21.5 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.spaceagle17.irisadditions.programs.EnergySwirlKeys;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.ShaderProgram;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris (LGPL-3.0), changed for IrisAdditions in 2027. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3475
@Mixin(value = ShaderManager.class, priority = 1500)
public abstract class ShaderManagerMixin {
    @ModifyReturnValue(method = "convertToShaderKey", at = @At("RETURN"), remap = false)
    private static ShaderKey irisAdditions$useEnergySwirl(ShaderKey original, @Local(argsOnly = true) ShaderProgram program) {
        return program == CoreShaders.RENDERTYPE_ENERGY_SWIRL ? EnergySwirlKeys.replace(original) : original;
    }
}
*///?}
