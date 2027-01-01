package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.21.2 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.spaceagle17.irisadditions.programs.EnergySwirlKeys;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.ShaderRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.programs.ShaderMap;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Mixin;

// Adapted from Iris (LGPL-3.0), changed for IrisAdditions in 2027. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3475
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @WrapMethod(method = "getRendertypeEnergySwirlShader")
    private static ShaderInstance irisAdditions$useEnergySwirl(Operation<ShaderInstance> operation) {
        ShaderInstance original = operation.call();
        if (!(Iris.getPipelineManager().getPipelineNullable() instanceof ShaderRenderingPipeline pipeline)) return original;

        ShaderMap shaders = pipeline.getShaderMap();
        for (ShaderKey key : new ShaderKey[]{ShaderKey.ENTITIES_CUTOUT, ShaderKey.SHADOW_ENTITIES_CUTOUT}) {
            if (original == shaders.getShader(key)) return shaders.getShader(EnergySwirlKeys.replace(key));
        }
        return original;
    }
}
*///?}
