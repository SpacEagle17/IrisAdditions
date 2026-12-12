package com.spaceagle17.irisadditions.mixin.features.blockTagSupport;

//? if forge {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.irisshaders.iris.shaderpack.materialmap.BlockEntry;
import net.irisshaders.iris.shaderpack.materialmap.BlockMaterialMapping;
import net.irisshaders.iris.shaderpack.materialmap.BlockRenderType;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/01bce9566cf7a4a10b4828a0998b67f58c1f3598
// https://github.com/IrisShaders/Iris/commit/c56c41e7df8d9a52f2cfed7e534af999fb03ba4d
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = BlockMaterialMapping.class, remap = false)
public abstract class BlockMaterialMappingMixin {
    @Shadow
    private static void addBlockStates(BlockEntry entry, Object2IntMap<BlockState> idMap, int intId) {}

    // Tags are only added after all single blocks, so those take priority
    @Inject(method = "addBlockStates", at = @At("HEAD"), cancellable = true)
    private static void irisAdditions$leaveOutTags(BlockEntry entry, Object2IntMap<BlockState> idMap, int intId,
                                                   CallbackInfo ci) {
        if (irisAdditions$isTag(entry.id())) ci.cancel();
    }

    @Inject(method = "createBlockStateIdMap", at = @At("RETURN"))
    private static void irisAdditions$addTags(Int2ObjectMap<List<BlockEntry>> blockPropertiesMap,
                                              CallbackInfoReturnable<Object2IntMap<BlockState>> cir) {
        blockPropertiesMap.forEach((intId, entries) -> {
            for (BlockEntry entry : entries) {
                if (irisAdditions$isTag(entry.id())) irisAdditions$addTag(entry, cir.getReturnValue(), intId);
            }
        });
    }

    @ModifyVariable(method = "createBlockTypeMap", at = @At("HEAD"), argsOnly = true)
    private static Map<NamespacedId, BlockRenderType> irisAdditions$skipTags(Map<NamespacedId, BlockRenderType> blockTypes) {
        Map<NamespacedId, BlockRenderType> blocks = new HashMap<>(blockTypes);
        for (NamespacedId id : blockTypes.keySet()) {
            if (!irisAdditions$isTag(id)) continue;
            Log.irisLogger.error("Cannot use a tag in the render type map: " + id.getNamespace() + ":" + id.getName());
            blocks.remove(id);
        }
        return blocks;
    }

    @Unique
    private static boolean irisAdditions$isTag(NamespacedId id) {
        return Features.BLOCK_TAG_SUPPORT.isEnabled() && (id.getNamespace().startsWith("%") || id.getName().startsWith("%"));
    }

    @Unique
    private static void irisAdditions$addTag(BlockEntry entry, Object2IntMap<BlockState> idMap, int intId) {
        String name = (entry.id().getNamespace() + ":" + entry.id().getName()).replace("%", "");
        Optional<TagKey<Block>> tag = BuiltInRegistries.BLOCK.getTagNames()
                .filter(t -> t.location().toString().equalsIgnoreCase(name))
                .findFirst();

        if (tag.isEmpty()) {
            Log.irisLogger.warn("Failed to find the tag " + name);
            return;
        }

        for (Holder<Block> block : BuiltInRegistries.BLOCK.getTagOrEmpty(tag.get())) {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block.value());
            addBlockStates(new BlockEntry(new NamespacedId(id.getNamespace(), id.getPath()), entry.propertyPredicates()),
                    idMap, intId);
        }
    }
}
*///?}
