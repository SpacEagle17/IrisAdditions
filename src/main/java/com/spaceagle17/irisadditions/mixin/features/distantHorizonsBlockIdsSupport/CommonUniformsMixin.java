package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.distanthorizons.DHWaterColor;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.properties.PackDirectives;
import net.irisshaders.iris.uniforms.CommonUniforms;
import net.irisshaders.iris.uniforms.FrameUpdateNotifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CommonUniforms.class, remap = false)
public abstract class CommonUniformsMixin {
    @Inject(method = "addNonDynamicUniforms", at = @At("TAIL"))
    private static void irisAdditions$addWaterColor(UniformHolder uniforms, IdMap idMap, PackDirectives directives,
                                                    FrameUpdateNotifier updateNotifier, CallbackInfo ci) {
        if (Features.DISTANT_HORIZONS_BLOCK_IDS.isEnabled()) {
            uniforms.uniform3f(UniformUpdateFrequency.PER_FRAME, "dhWaterAverageColor", DHWaterColor::getWaterAverageColor);
        }
    }
}
*///?}
