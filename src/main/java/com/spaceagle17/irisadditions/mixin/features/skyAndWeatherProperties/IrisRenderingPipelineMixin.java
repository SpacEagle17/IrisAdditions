package com.spaceagle17.irisadditions.mixin.features.skyAndWeatherProperties;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.properties.ShaderPropertiesToggles;
import com.spaceagle17.irisadditions.mixin.shaderProperties.ShaderPackAccessor;
import net.irisshaders.iris.pathways.HorizonRenderer;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/81f2c3c15a778da48a7a5f72d38142d71bae6deb
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin implements ShaderPropertiesToggles.Holder {
    @Shadow
    @Final
    private ShaderPack pack;

    @Override
    public ShaderPropertiesToggles irisAdditions$getToggles() {
        if (!Features.SKY_AND_WEATHER_PROPERTIES.isEnabled()) return ShaderPropertiesToggles.ALL;

        Object properties = ((ShaderPackAccessor) pack).irisAdditions$getShaderProperties();
        return ((ShaderPropertiesToggles.Holder) properties).irisAdditions$getToggles();
    }

    @WrapWithCondition(
            method = "beginLevelRendering",
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/pathways/HorizonRenderer;renderHorizon")
    )
    private boolean irisAdditions$drawHorizon(HorizonRenderer renderer, Matrix4f modelView, Matrix4f projection,
                                              ShaderInstance shader) {
        return irisAdditions$getToggles().sky;
    }
}
*///?}
