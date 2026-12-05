package com.spaceagle17.irisadditions.mixin;

import java.util.ArrayList;
import java.util.List;

// Mixins that only exist on some versions or loaders. All others go in iris_additions.mixins.json
public final class VersionedMixins {
    private VersionedMixins() {}

    public static List<String> list() {
        List<String> mixins = new ArrayList<>();
        // Use the same condition as on the mixin class, and give it @SuppressWarnings({"unused", "UnusedMixin"})
        // One block per condition, ordered by version and then by loader

        //? if <1.20.5 {
        /*mixins.add("features.entityIdBackports.EntityRenderDispatcherMixin");
        mixins.add("features.entityIdBackports.EntityRendererMixin");
        mixins.add("features.hideGUIKeybind.ShaderPackScreenMixin");
        mixins.add("features.programBackports.IrisChunkProgramOverridesMixin");
        mixins.add("features.programBackports.IrisRenderingPipelineAccessor");
        mixins.add("features.programBackports.ProgramIdMixin");
        mixins.add("features.programBackports.ShaderKeyMixin");
        mixins.add("features.programBackports.ShaderMapMixin");
        mixins.add("features.programBackports.SodiumTerrainPipelineMixin");
        mixins.add("features.skyAndWeatherProperties.FeatureFlagsMixin");
        mixins.add("features.skyAndWeatherProperties.IrisRenderingPipelineMixin");
        mixins.add("features.skyAndWeatherProperties.LevelRendererMixin");
        mixins.add("features.skyAndWeatherProperties.ShaderPackAccessor");
        mixins.add("fixes.blockAtlasMipmapsFix.CustomTextureManagerMixin");
        *///?}

        //? if >=1.21 <1.21.2 {
        /*mixins.add("fixes.shadowBlockEntitiesFix.ShadowRendererMixin");
        *///?}

        //? if <=1.21.10 {
        /*mixins.add("fixes.folderPackCheckFix.IrisMixin");
        *///?}

        //? if <=1.21.11 {
        /*mixins.add("features.moreColorBuffers.PackRenderTargetDirectivesMixin");
        mixins.add("features.moreStorageBuffers.ShaderPropertiesMixin");
        mixins.add("features.shorterHoverTime.ShaderPackScreenMixin");
        mixins.add("fixes.heldLightLevelFix.BlockItemMixin");
        mixins.add("uniforms.IrisMixin");
        mixins.add("uniforms.PBRTextureManagerMixin");
        mixins.add("uniforms.TextureStateAccessor");
        *///?}

        //? if >=1.21.2 <=1.21.11 {
        /*mixins.add("features.programBackports.BlockTranslucentMixin");
        *///?}

        //? if >=1.21.2 <1.21.6 {
        /*mixins.add("fixes.hideGUIButtonFadeFix.ShaderPackOptionListMixin");
        *///?}

        //? if >=1.21.4 <=1.21.8 {
        /*mixins.add("fixes.skyRenderStageFix.SkyRendererMixin");
        *///?}

        //? if >=1.21.4 <=1.21.11 {
        /*mixins.add("fixes.rainRenderStageFix.WeatherEffectRendererMixin");
        *///?}

        //? if >=1.21.5 <=1.21.11 {
        /*mixins.add("fixes.horizonPerformanceFix.HorizonRendererMixin");
        *///?}

        //? if >=1.21.9 {
        mixins.add("features.entityIdBackports.ShadowFeatureRendererMixin");
        //?}

        //? if >=1.21.9 <=1.21.11 {
        /*mixins.add("features.entityIdBackports.NameTagFeatureRendererMixin");
        *///?}

        //? if >=1.21.9 <=26.2 {
        /*mixins.add("features.clampedEndFlashAngle.EndFlashStateMixin");
        *///?}

        //? if >=26.3 {
        mixins.add("features.entityIdBackports.SubmitNodeCollectionMixin");
        //?}

        //? if forge {
        /*mixins.add("features.blockTagSupport.BlockMaterialMappingMixin");
        mixins.add("features.blockTagSupport.IdMapMixin");
        mixins.add("features.blockTagSupport.IrisRenderingPipelineMixin");
        mixins.add("features.programBackports.ProgramSetMixin");
        mixins.add("uniforms.BiomeAmbientSoundsHandlerMixin");
        mixins.add("uniforms.GameRendererInvoker");
        mixins.add("uniforms.LocalPlayerAccessor");
        *///?}

        return mixins;
    }
}
