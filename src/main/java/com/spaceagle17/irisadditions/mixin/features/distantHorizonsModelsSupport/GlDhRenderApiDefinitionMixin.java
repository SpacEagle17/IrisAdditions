package com.spaceagle17.irisadditions.mixin.features.distantHorizonsModelsSupport;

//? if <=26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.seibel.distanthorizons.api.enums.rendering.EDhApiTerrainVertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.distanthorizons.DHModelProgram;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.compat.dh.DHCompat;
import net.irisshaders.iris.compat.dh.DHCompatInternal;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/IrisShaders/Iris/commit/e2e55d6c004afa29d3504b47102dd7a3d361dc72
// DH uses its old vertex format with shaders. We need to force the new one on as DH assumes that no iris supports it.
// Up to 1.21.11 the DH jar has a second copy of this class for Forge and NeoForge
@Pseudo
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(targets = {
        "com.seibel.distanthorizons.common.render.openGl.GlDhRenderApiDefinition",
        //? if forge {
        /^"com.seibel.distanthorizons.common.render.openGl.GlDhRenderApiDefinition_forge",
        ^///?}
        //? if neoforge && <26.1 {
        /^"com.seibel.distanthorizons.common.render.openGl.GlDhRenderApiDefinition_neoforge",
        ^///?}
}, remap = false)
public abstract class GlDhRenderApiDefinitionMixin {
    @ModifyReturnValue(method = "getTerrainVertexFormat", at = @At("RETURN"))
    private EDhApiTerrainVertexFormat irisAdditions$useModelFormat(EDhApiTerrainVertexFormat format) {
        if (!Features.DISTANT_HORIZONS_MODELS.isEnabled() || !irisAdditions$shaderDrawsModels()) return format;
        return EDhApiTerrainVertexFormat.POS_META_COLOR_MATERIAL_NORMAL_TEXTURE_OFFSET;
    }

    // Also asked by the LOD building threads of Distant Horizons, so this only reads
    @Unique
    private static boolean irisAdditions$shaderDrawsModels() {
        WorldRenderingPipeline pipeline = Iris.getPipelineManager().getPipelineNullable();
        if (pipeline == null) return false;
        DHCompat compat = pipeline.getDHCompat();
        return compat != null && compat.getInstance() instanceof DHCompatInternal internal && internal.shouldOverride
                && (Object) internal.getSolidShader() instanceof DHModelProgram program && program.irisAdditions$drawsModels();
    }
}
*///?}
