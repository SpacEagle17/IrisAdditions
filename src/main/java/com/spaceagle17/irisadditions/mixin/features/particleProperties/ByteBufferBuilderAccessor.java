package com.spaceagle17.irisadditions.mixin.features.particleProperties;

//? if >=1.21.6 {
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ByteBufferBuilder.class)
public interface ByteBufferBuilderAccessor {
    @Accessor("capacity")
    long irisAdditions$getCapacity();

    @Accessor("maxCapacity")
    long irisAdditions$getMaxCapacity();
}
//?}
