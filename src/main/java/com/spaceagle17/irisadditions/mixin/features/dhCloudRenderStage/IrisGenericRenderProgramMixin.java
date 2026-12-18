package com.spaceagle17.irisadditions.mixin.features.dhCloudRenderStage;

//? if <=26.2 {
/*import com.seibel.distanthorizons.api.interfaces.render.IDhApiRenderableBoxGroup;
import com.seibel.distanthorizons.api.methods.events.sharedParameterObjects.DhApiRenderParam;
import com.seibel.distanthorizons.api.objects.math.DhApiVec3d;
import com.seibel.distanthorizons.api.objects.render.DhApiRenderableBoxGroupShading;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.compat.dh.IrisGenericRenderProgram;
import net.irisshaders.iris.layer.GbufferPrograms;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// https://github.com/IrisShaders/Iris/pull/3555
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisGenericRenderProgram.class, remap = false)
public abstract class IrisGenericRenderProgramMixin {
    @Inject(method = "fillIndirectUniformData", at = @At("HEAD"))
    private void irisAdditions$setCloudStage(DhApiRenderParam renderParam, DhApiRenderableBoxGroupShading shading,
                                             IDhApiRenderableBoxGroup group, DhApiVec3d camPos, CallbackInfo ci) {
        if (Features.DH_CLOUD_RENDER_STAGE.isEnabled()) {
            boolean cloud = group.getResourceLocationPath().equalsIgnoreCase("Clouds");
            GbufferPrograms.setOverridePhase(cloud ? WorldRenderingPhase.CLOUDS : null);
        }
    }

    @Inject(method = "unbind", at = @At("HEAD"))
    private void irisAdditions$clearCloudStage(CallbackInfo ci) {
        if (Features.DH_CLOUD_RENDER_STAGE.isEnabled()) {
            GbufferPrograms.setOverridePhase(null);
        }
    }
}
*///?}
