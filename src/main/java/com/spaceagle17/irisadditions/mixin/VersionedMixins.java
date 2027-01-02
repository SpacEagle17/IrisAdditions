package com.spaceagle17.irisadditions.mixin;

import java.util.ArrayList;
import java.util.List;

// Mixins that only exist on some versions or loaders. All others go in iris_additions.mixins.json
public final class VersionedMixins {
    private VersionedMixins() {}

    public static List<String> list() {
        List<String> mixins = new ArrayList<>();
        // Use the same condition as on the mixin class
        // One block per condition, ordered by version and then by loader

        //? if <1.20.5 {
        /*mixins.add("features.entityIdBackports.current_player.EntityRenderDispatcherMixin");
        mixins.add("features.entityIdBackports.name_tag.EntityRendererMixin");
        mixins.add("features.hideGUIKeybind.ShaderPackScreenMixin");
        mixins.add("fixes.midTexCoordFix.SodiumCoreTransformerMixin");
        mixins.add("fixes.shaderPackCrashFix.SodiumCoreTransformerMixin");
        mixins.add("features.programBackports.IrisChunkProgramOverridesMixin");
        mixins.add("features.programBackports.IrisRenderingPipelineAccessor");
        mixins.add("features.programBackports.shadow_block.ShaderMapMixin");
        mixins.add("features.programBackports.SodiumTerrainPipelineAccessor");
        mixins.add("features.programBackports.SodiumTerrainPipelineMixin");
        mixins.add("features.skyAndWeatherProperties.FeatureFlagsMixin");
        mixins.add("features.skyAndWeatherProperties.IrisRenderingPipelineMixin");
        mixins.add("features.skyAndWeatherProperties.LevelRendererMixin");
        mixins.add("fixes.blockAtlasMipmapsFix.CustomTextureManagerMixin");
        mixins.add("features.parallelShaderCompile.ParametersMixin");
        mixins.add("features.parallelShaderCompile.TriMixin");
        *///?}

        //? if >=1.21 <1.21.2 {
        /*mixins.add("fixes.shadowBlockEntitiesFix.ShadowRendererMixin");
        mixins.add("fixes.vanillaCloudsFix.CloudRendererMixin");
        *///?}

        //? if <1.21.2 {
        /*mixins.add("features.programBackports.GameRendererMixin");
        mixins.add("features.parallelShaderCompile.IrisRenderingPipelineMixin");
        mixins.add("fixes.staleItemIdFix.ItemRendererMixin");
        *///?}

        //? if <26.3 {
        /*mixins.add("features.parallelShaderCompile.ShaderCreatorMixin");
        *///?}

        //? if >=1.21.2 <26.3 {
        /*mixins.add("features.parallelShaderCompile.ShaderLoadingMapMixin");
        *///?}

        //? if <=1.21.10 {
        /*mixins.add("fixes.folderPackCheckFix.IrisMixin");
        *///?}

        //? if <=1.21.11 {
        /*mixins.add("features.moreColorBuffers.PackRenderTargetDirectivesMixin");
        mixins.add("features.moreStorageBuffers.ShaderPropertiesMixin");
        mixins.add("features.shorterHoverTime.ShaderPackScreenMixin");
        mixins.add("fixes.heldLightLevelFix.BlockItemMixin");
        mixins.add("uniforms.textureReloadCount.IrisMixin");
        mixins.add("uniforms.textureReloadCount.PBRTextureManagerMixin");
        mixins.add("uniforms.TextureStateAccessor");
        *///?}

        //? if <26.2 {
        /*mixins.add("fixes.atMidBlockLightLevelFix.IrisVertexFormatsMixin");
        *///?}

        //? if <=26.2 {
        /*mixins.add("features.distantHorizonsBlockIdsSupport.BlockRenderRegistryMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.CommonUniformsMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.DHGenericTransformerMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.DHTerrainTransformerMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.IrisLodRenderProgramMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.SpriteContentsAccessor");
        mixins.add("features.distantHorizonsBlockIdsSupport.TransformPatcherMixin");
        mixins.add("features.distantHorizonsBlockIdsSupport.WorldRenderingPipelineMixin");
        mixins.add("features.distantHorizonsModelsSupport.DHTerrainTransformerMixin");
        mixins.add("features.distantHorizonsModelsSupport.WorldRenderingPipelineMixin");
        mixins.add("features.distantHorizonsModelsSupport.IrisLodRenderProgramMixin");
        mixins.add("features.distantHorizonsTexturesSupport.DHGenericTransformerMixin");
        mixins.add("features.distantHorizonsTexturesSupport.DHTerrainTransformerMixin");
        mixins.add("features.distantHorizonsTexturesSupport.IrisLodRenderProgramMixin");
        mixins.add("features.realtimeSettings.IrisAccessor");
        mixins.add("features.realtimeSettings.IrisRenderingPipelineMixin");
        mixins.add("features.realtimeSettings.JcppProcessorMixin");
        mixins.add("features.realtimeSettings.OptionAnnotatedSourceMixin");
        mixins.add("features.realtimeSettings.PropertiesPreprocessorMixin");
        mixins.add("features.realtimeSettings.ShaderPackMixin");
        mixins.add("features.realtimeSettings.ShaderPackOptionListMixin");
        mixins.add("features.realtimeSettings.ShaderPackOptionsMixin");
        mixins.add("features.realtimeSettings.ShaderPackScreenMixin");
        mixins.add("features.realtimeSettings.ShaderPropertiesMixin");
        mixins.add("features.realtimeSettings.SliderElementWidgetMixin");
        mixins.add("features.realtimeSettings.StringElementWidgetMixin");
        mixins.add("fixes.dhWaterCullingFix.LodRendererEventsMixin");
        mixins.add("fixes.dhLodDepthFix.DHCompatInternalMixin");
        mixins.add("features.dhCloudRenderStage.IrisGenericRenderProgramMixin");
        *///?}

        //? if >=1.21.2 <=1.21.11 {
        /*mixins.add("features.programBackports.gbuffers_block_translucent.BlockTranslucentMixin");
        *///?}

        //? if >=1.21.2 <1.21.5 {
        /*mixins.add("features.programBackports.ShaderManagerMixin");
        *///?}

        //? if >=1.21.5 {
        mixins.add("features.programBackports.IrisPipelinesMixin");
        //?}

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

        //? if >=1.21.6 {
        mixins.add("fixes.hideGUIBackgroundFix.ShaderPackScreenMixin");
        //?}

        //? if >=1.21.9 {
        mixins.add("features.entityIdBackports.entity_shadow.ShadowFeatureRendererMixin");
        //?}

        //? if >=1.21.9 <=1.21.11 {
        /*mixins.add("features.entityIdBackports.name_tag.NameTagFeatureRendererMixin");
        *///?}

        //? if >=1.21.9 <=26.2 {
        /*mixins.add("features.clampedEndFlashAngle.EndFlashStateMixin");
        *///?}

        mixins.add("features.particleProperties.BufferBuilderMixin");
        mixins.add("features.particleProperties.IdMapMixin");
        mixins.add("features.particleProperties.ParticleEngineMixin");
        mixins.add("features.particleProperties.ParticleMixin");
        mixins.add("features.particleProperties.ShaderAttributeInputsMixin");
        mixins.add("features.particleProperties.ShaderKeyMixin");
        mixins.add("features.particleProperties.SparkParticleMixin");
        mixins.add("features.particleProperties.TerrainParticleMixin");
        mixins.add("features.particleProperties.VanillaTransformerMixin");

        //? if <1.21.2 {
        /*mixins.add("features.particleProperties.LevelRendererMixin");
        *///?}

        //? if >=1.21.3 {
        mixins.add("features.particleProperties.WeatherEffectRendererMixin");
        //?}

        //? if >=26.1 {
        mixins.add("fixes.dhTextureOutlineFix.DHTerrainTransformerMixin");
        //?}

        //? if >=26.2 {
        mixins.add("features.particleProperties.StagedVertexBufferMixin");
        mixins.add("features.particleProperties.QuadParticleFeatureRendererMixin");
        //?}

        //? if >=1.21.9 {
        mixins.add("features.particleProperties.QuadParticleGroupMixin");
        mixins.add("features.particleProperties.QuadParticleStorageMixin");
        //?}

        //? if >=1.21.9 <26.2 {
        /*mixins.add("features.particleProperties.QuadParticleRenderStateMixin");
        *///?}

        //? if >=1.21.5 <1.21.9 {
        /*mixins.add("features.particleProperties.BufferSegmentRendererMixin");
        *///?}

        //? if >=1.21.5 <26.2 {
        /*mixins.add("features.particleProperties.RenderPipelineFormatMixin");
        mixins.add("features.particleProperties.RenderTypeMixin");
        *///?}

        //? if >=26.2 <26.3 {
        /*mixins.add("features.particleProperties.RenderPipelineMixin");
        mixins.add("fixes.centerDepthSmoothFix.CenterDepthSamplerMixin");
        mixins.add("fixes.customDepthTextureFix.CommonTransformerMixin");
        mixins.add("fixes.customDepthTextureFix.ParametersMixin");
        *///?}

        //? if >=26.3 {
        mixins.add("features.particleProperties.IrisVertexFormatsMixin");
        mixins.add("features.particleProperties.IrisPipelinesMixin");
        //?}

        //? if >=26.3 {
        mixins.add("features.entityIdBackports.name_tag.SubmitNodeCollectionMixin");
        mixins.add("features.dhCloudRenderStage.DHCompatInternalMixin");
        mixins.add("fixes.dhLodDepthFix.RenderTargetsMixin");
        mixins.add("uniforms.isChangingRealtimeSetting.RealtimeSettingsMixin");
        mixins.add("uniforms.isChangingRealtimeSetting.ShaderPackScreenAccessor");
        //?}

        //? if forge {
        /*mixins.add("features.blockTagSupport.BlockMaterialMappingMixin");
        mixins.add("features.blockTagSupport.IdMapMixin");
        mixins.add("features.blockTagSupport.IrisRenderingPipelineMixin");
        mixins.add("features.programBackports.ProgramSetMixin");
        mixins.add("uniforms.constantMood.BiomeAmbientSoundsHandlerMixin");
        mixins.add("uniforms.currentSelectedBlockId.GameRendererInvoker");
        mixins.add("uniforms.constantMood.LocalPlayerAccessor");
        *///?}

        return mixins;
    }
}
