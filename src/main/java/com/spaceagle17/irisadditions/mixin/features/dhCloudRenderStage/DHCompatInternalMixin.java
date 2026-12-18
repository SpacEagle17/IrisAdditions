package com.spaceagle17.irisadditions.mixin.features.dhCloudRenderStage;

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.seibel.distanthorizons.api.interfaces.render.IDhApiRenderableBoxGroup;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.compat.dh.DHCompatInternal;
import net.irisshaders.iris.layer.GbufferPrograms;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import org.spongepowered.asm.mixin.Mixin;

// https://github.com/IrisShaders/Iris/pull/3555
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = DHCompatInternal.class, remap = false)
public abstract class DHCompatInternalMixin {
    @WrapMethod(method = "renderGeneric")
    private void irisAdditions$setCloudStage(IDhApiRenderableBoxGroup group, Operation<Void> original) {
        if (!Features.DH_CLOUD_RENDER_STAGE.isEnabled() || !group.getResourceLocationPath().equalsIgnoreCase("Clouds")) {
            original.call(group);
            return;
        }
        GbufferPrograms.setOverridePhase(WorldRenderingPhase.CLOUDS);
        original.call(group);
        GbufferPrograms.setOverridePhase(null);
    }
}
//?}
