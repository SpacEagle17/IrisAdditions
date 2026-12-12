package com.spaceagle17.irisadditions.mixin.uniforms.isAdjustingRealtimeSetting;

//? if >=26.3 {
import net.irisshaders.iris.gui.element.widget.AbstractElementWidget;
import net.irisshaders.iris.gui.screen.ShaderPackScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderPackScreen.class, remap = false)
public interface ShaderPackScreenAccessor {
    @Accessor("draggedButton")
    AbstractElementWidget<?> irisAdditions$getDraggedButton();
}
//?}
