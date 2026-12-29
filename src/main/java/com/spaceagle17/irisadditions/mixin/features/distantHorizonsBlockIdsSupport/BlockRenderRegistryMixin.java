package com.spaceagle17.irisadditions.mixin.features.distantHorizonsBlockIdsSupport;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.distanthorizons.DHNewVertexFormat;
import com.spaceagle17.irisadditions.distanthorizons.DHUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

// Distant Horizons puts block models into this format by itself. Without the models setting, or a shader which
// cuts them out with their textures, plants would be solid shapes
@Pseudo
@Mixin(targets = "com.seibel.distanthorizons.core.dataObjects.render.textures.BlockRenderRegistry", remap = false)
public abstract class BlockRenderRegistryMixin {
    @ModifyReturnValue(method = "modelsDrawnAtDetailLevel", at = @At("RETURN"))
    private static boolean irisAdditions$onlyWithModelShaders(boolean drawn) {
        return drawn && DHUtils.allowsModels(DHNewVertexFormat.solidProgramReadingNewFormat());
    }
}
*///?}
