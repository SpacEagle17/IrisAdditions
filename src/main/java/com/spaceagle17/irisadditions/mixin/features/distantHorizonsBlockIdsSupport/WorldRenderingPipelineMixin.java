package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.distanthorizons.DHRenderDefinition;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.VanillaRenderingPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// The one without shaders too, as LODs have to be rebuilt after turning them off
@Mixin(value = {IrisRenderingPipeline.class, VanillaRenderingPipeline.class}, remap = false)
public abstract class WorldRenderingPipelineMixin {
    @Inject(method = "beginLevelRendering", at = @At("TAIL"))
    private void irisAdditions$updateDH(CallbackInfo ci) {
        DHRenderDefinition.update();
    }
}
*///?}
