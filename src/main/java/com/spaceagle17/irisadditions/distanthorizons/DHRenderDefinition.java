package com.spaceagle17.irisadditions.distanthorizons;

//? if <=26.2 {
/*import com.seibel.distanthorizons.api.DhApi;
import com.seibel.distanthorizons.api.enums.config.EDhApiDepthDirection;
import com.seibel.distanthorizons.api.enums.config.EDhApiDepthRange;
import com.seibel.distanthorizons.api.enums.config.EDhApiRenderingApi;
import com.seibel.distanthorizons.api.enums.rendering.EDhApiTerrainVertexFormat;
import com.seibel.distanthorizons.api.interfaces.block.IDhApiBlockStateWrapper;
import com.seibel.distanthorizons.api.interfaces.render.IDhApiBlazeTextureWrapper;
import com.seibel.distanthorizons.api.interfaces.render.renderDef.*;
import com.seibel.distanthorizons.api.interfaces.render.renderDef.objects.IDhApiGenericObjectVertexBufferContainer;
import com.seibel.distanthorizons.api.interfaces.render.renderDef.objects.IDhApiTerrainBufferContainer;
import com.seibel.distanthorizons.api.interfaces.render.renderDef.objects.IDhApiTerrainContainerUniformBufferWrapper;
import com.seibel.distanthorizons.api.interfaces.render.renderDef.objects.IDhApiVertexBufferWrapper;
import com.seibel.distanthorizons.api.objects.util.IDhApiReadOnlyList;
import com.seibel.distanthorizons.coreapi.interfaces.dependencyInjection.IOverrideInjector;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Objects;

// Adapted from Iris by LarveyOfficial (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3577
// https://github.com/IrisShaders/Iris/commit/e2e55d6c004afa29d3504b47102dd7a3d361dc72
public final class DHRenderDefinition extends AbstractDhApiRenderDefinition {
    // What the current LODs were built with
    private static boolean builtNewFormat;
    private static boolean builtModels = true;
    private static Object2IntMap<BlockState> builtIds;

    // One above the default of other mods, which would replace ours otherwise. Ours passes on to theirs
    private static final int PRIORITY = IOverrideInjector.DEFAULT_NON_CORE_OVERRIDE_PRIORITY + 1;

    private DHRenderDefinition() {}

    public static void update() {
        // Also again after another mod has removed all overrides
        if (DhApi.overrides.get(AbstractDhApiRenderDefinition.class, PRIORITY) == null) {
            DhApi.overrides.bind(AbstractDhApiRenderDefinition.class, new DHRenderDefinition());
        }
        // Older versions change the format for new shaders, which rebuilds the LODs by itself
        if (!DHNewVertexFormat.isSupportedByDH()) return;

        Object solid = DHNewVertexFormat.solidProgramReadingNewFormat();
        boolean newFormat = solid != null;
        boolean models = DHUtils.allowsModels(solid);
        Object2IntMap<BlockState> ids = WorldRenderingSettings.INSTANCE.getBlockStateIds();

        boolean changed = newFormat != builtNewFormat || models != builtModels || !Objects.equals(ids, builtIds);
        if (changed && DhApi.Delayed.renderProxy != null) DhApi.Delayed.renderProxy.clearRenderDataCache();

        builtNewFormat = newFormat;
        builtModels = models;
        builtIds = ids;
    }

    // The definition of another mod if there is one, else the one of Distant Horizons
    private static AbstractDhApiRenderDefinition wrapped() {
        AbstractDhApiRenderDefinition other = DhApi.overrides.get(AbstractDhApiRenderDefinition.class,
                IOverrideInjector.DEFAULT_NON_CORE_OVERRIDE_PRIORITY);
        return other != null ? other : DhApi.overrides.get(AbstractDhApiRenderDefinition.class, IOverrideInjector.CORE_PRIORITY);
    }

    @Override
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public EDhApiTerrainVertexFormat getTerrainVertexFormat() {
        if (DHNewVertexFormat.solidProgramReadingNewFormat() != null) {
            return EDhApiTerrainVertexFormat.INDEXED_POS_TEXTURE_SIZE_COLORS_OFFSET_BLOCK_MATERIAL_META;
        }
        // Older versions use their old format with shaders, as they assume that no Iris can draw their models
        if (!DHNewVertexFormat.isSupportedByDH() && DHUtils.shaderDrawsModels(DHUtils.solidProgram())) {
            return EDhApiTerrainVertexFormat.POS_META_COLOR_MATERIAL_NORMAL_TEXTURE_OFFSET;
        }
        return wrapped().getTerrainVertexFormat();
    }

    @Override
    public int getBlockId(IDhApiBlockStateWrapper state) {
        Object2IntMap<BlockState> ids = WorldRenderingSettings.INSTANCE.getBlockStateIds();
        // The shader gets this minus 1, so blocks without an ID are -1
        return ids == null ? 0 : ids.getOrDefault((BlockState) state.getWrappedMcObject(), -1) + 1;
    }

    @Override
    public IDhApiTerrainRenderer getTerrainRenderer() {
        IDhApiTerrainRenderer renderer = wrapped().getTerrainRenderer();
        return (params, pass, buffers) -> {
            DHNewVertexFormat.renderPass = pass.ordinal();
            renderer.render(params, pass, buffers == null ? null : new DetailLevelTracker(buffers));
        };
    }

    private record DetailLevelTracker(IDhApiReadOnlyList<? extends IDhApiTerrainBufferContainer> buffers)
            implements IDhApiReadOnlyList<IDhApiTerrainBufferContainer> {
        @Override
        public IDhApiTerrainBufferContainer get(int index) {
            IDhApiTerrainBufferContainer buffer = buffers.get(index);
            DHNewVertexFormat.detailLevel = buffer.getDetailLevel();
            return buffer;
        }

        @Override
        public int size() {
            return buffers.size();
        }
    }

    @Override
    public String getName() {
        return wrapped().getName();
    }

    @Override
    public EDhApiDepthDirection getDepthDirection() {
        return wrapped().getDepthDirection();
    }

    @Override
    public EDhApiDepthRange getDepthRange() {
        return wrapped().getDepthRange();
    }

    @Override
    public EDhApiRenderingApi getRenderApi() {
        return wrapped().getRenderApi();
    }

    @Override
    public boolean isNativeRenderer() {
        return wrapped().isNativeRenderer();
    }

    @Override
    public IDhApiMetaRenderer getMetaRenderer() {
        return wrapped().getMetaRenderer();
    }

    @Override
    public IDhApiSsaoRenderer getSsaoRenderer() {
        return wrapped().getSsaoRenderer();
    }

    @Override
    public IDhApiFogRenderer getFogRenderer() {
        return wrapped().getFogRenderer();
    }

    @Override
    public IDhApiFarFadeRenderer getFarFadeRenderer() {
        return wrapped().getFarFadeRenderer();
    }

    @Override
    public IDhApiAntiAliasRenderer getAntiAliasRenderer() {
        return wrapped().getAntiAliasRenderer();
    }

    @Override
    public IDhApiDebugWireframeRenderer getDebugWireframeRenderer() {
        return wrapped().getDebugWireframeRenderer();
    }

    @Override
    public IDhApiVanillaFadeRenderer getVanillaFadeRenderer() {
        return wrapped().getVanillaFadeRenderer();
    }

    @Override
    public IDhApiTestTriangleRenderer getTestTriangleRenderer() {
        return wrapped().getTestTriangleRenderer();
    }

    @Override
    public IDhApiGenericRenderer getGenericRenderer() {
        return wrapped().getGenericRenderer();
    }

    @Override
    public IDhApiBlockTextureAtlas getTextureAtlasWrapper() {
        return wrapped().getTextureAtlasWrapper();
    }

    @Override
    public IDhApiModelTable getModelTableWrapper() {
        return wrapped().getModelTableWrapper();
    }

    @Override
    public IDhApiBlazeTextureWrapper getDepthTextureWrapper() {
        return wrapped().getDepthTextureWrapper();
    }

    @Override
    public IDhApiVertexBufferWrapper createVboWrapper(String name) {
        return wrapped().createVboWrapper(name);
    }

    @Override
    public IDhApiTerrainContainerUniformBufferWrapper createLodContainerUniformWrapper() {
        return wrapped().createLodContainerUniformWrapper();
    }

    @Override
    public IDhApiGenericObjectVertexBufferContainer createGenericObjectVboContainer() {
        return wrapped().createGenericObjectVboContainer();
    }
}
*///?}
