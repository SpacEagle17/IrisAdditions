package com.spaceagle17.irisadditions.mixin.features.blockTagSupport;

//? if forge {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.feature.Features;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.materialmap.BlockEntry;
import net.irisshaders.iris.shaderpack.materialmap.BlockMaterialMapping;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/01bce9566cf7a4a10b4828a0998b67f58c1f3598
// Moves the block IDs from the constructor to the first frame, as the tags of a server arrive after the pipeline is made
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin {
    @Shadow @Final private ShaderPack pack;

    @Unique private boolean irisAdditions$initializedBlockIds;

    @WrapOperation(
            method = "<init>",
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/materialmap/BlockMaterialMapping;createBlockStateIdMap(Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;)Lit/unimi/dsi/fastutil/objects/Object2IntMap;")
    )
    private Object2IntMap<BlockState> irisAdditions$createBlockIdsLater(Int2ObjectMap<List<BlockEntry>> blockProperties,
                                                                        Operation<Object2IntMap<BlockState>> original) {
        return Features.BLOCK_TAG_SUPPORT.isEnabled() ? Object2IntMaps.emptyMap() : original.call(blockProperties);
    }

    @Inject(method = "beginLevelRendering", at = @At("HEAD"))
    private void irisAdditions$initializeBlockIds(CallbackInfo ci) {
        if (irisAdditions$initializedBlockIds || !Features.BLOCK_TAG_SUPPORT.isEnabled()) return;

        WorldRenderingSettings.INSTANCE.setBlockStateIds(BlockMaterialMapping.createBlockStateIdMap(pack.getIdMap().getBlockProperties()));
        Minecraft.getInstance().levelRenderer.allChanged();
        irisAdditions$initializedBlockIds = true;
    }
}
*///?}
