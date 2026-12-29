package com.spaceagle17.irisadditions.mixin.features.distantHorizonsModelsSupport;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHRenderDefinition;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.VanillaRenderingPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// From DH 3.5.0 on distantHorizonsBlockIdsSupport does this, which older versions don't get
@Mixin(value = {IrisRenderingPipeline.class, VanillaRenderingPipeline.class}, remap = false)
public abstract class WorldRenderingPipelineMixin {
    @Inject(method = "beginLevelRendering", at = @At("TAIL"))
    private void irisAdditions$updateDH(CallbackInfo ci) {
        if (!DHNewVertexFormat.isSupportedByDH()) DHRenderDefinition.update();
    }
}
*///?}
