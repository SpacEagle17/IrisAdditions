package com.spaceagle17.irisadditions.mixin.fixes.heldLightLevelFix;

//? if <=1.21.11 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.api.v0.item.IrisItemLightProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

//? if <1.20.5 {
/^import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Unique;
^///?} else {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.BlockItemStateProperties;
//?}

// Adapted from Iris by GeForceLegend (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3059
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(BlockItem.class)
public abstract class BlockItemMixin implements IrisItemLightProvider {
    // Iris changes the interface's method, which Mixin on Forge can't inject into
    @Override
    public int getLightEmission(Player player, ItemStack stack) {
        BlockState state = ((BlockItem) (Object) this).getBlock().defaultBlockState();
        if (Fixes.HELD_LIGHT_LEVEL.isEnabled()) {
            //? if <1.20.5 {
            /^CompoundTag tag = stack.getTagElement("BlockStateTag");
            if (tag != null) {
                for (String name : tag.getAllKeys()) {
                    Property<?> property = state.getBlock().getStateDefinition().getProperty(name);
                    if (property != null) state = irisAdditions$setValue(state, property, tag.get(name).getAsString());
                }
            }
            ^///?} else {
            state = stack.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY).apply(state);
            //?}
        }
        return state.getLightEmission();
    }

    //? if <1.20.5 {
    /^@Unique
    private static <T extends Comparable<T>> BlockState irisAdditions$setValue(BlockState state, Property<T> property, String value) {
        return property.getValue(value).map(parsed -> state.setValue(property, parsed)).orElse(state);
    }
    ^///?}
}
*///?}
