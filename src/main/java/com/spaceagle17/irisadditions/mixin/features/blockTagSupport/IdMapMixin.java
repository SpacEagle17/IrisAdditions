package com.spaceagle17.irisadditions.mixin.features.blockTagSupport;

//? if forge {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.materialmap.BlockEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;

// https://github.com/IrisShaders/Iris/commit/01bce9566cf7a4a10b4828a0998b67f58c1f3598
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IdMap.class, remap = false)
public abstract class IdMapMixin {
    // The order of the file decides which ID a block in two tags gets
    @ModifyVariable(method = "parseBlockMap", at = @At("STORE"), ordinal = 0)
    private static Int2ObjectMap<List<BlockEntry>> irisAdditions$keepFileOrder(Int2ObjectMap<List<BlockEntry>> entriesById) {
        return Features.BLOCK_TAG_SUPPORT.isEnabled() ? new Int2ObjectLinkedOpenHashMap<>() : entriesById;
    }
}
*///?}
