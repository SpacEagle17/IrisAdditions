package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import net.irisshaders.iris.uniforms.custom.CustomUniformFixedInputUniformsHolder;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = CustomUniforms.class, remap = false)
public interface CustomUniformsAccessor {
    @Accessor("inputHolder")
    CustomUniformFixedInputUniformsHolder irisAdditions$getInputHolder();
}
*///?}
