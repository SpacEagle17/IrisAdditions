package com.spaceagle17.irisadditions.uniforms;

import com.spaceagle17.irisadditions.core.uniform.UniformBackports;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.minecraft.client.Minecraft;

//? if >=26.3 {
import com.spaceagle17.irisadditions.mixin.uniforms.isChangingRealtimeSetting.ShaderPackScreenAccessor;
import net.irisshaders.iris.gui.screen.ShaderPackScreen;
//?} else {
/*import com.spaceagle17.irisadditions.realtime.RealtimeScreen;
*///?}

import static net.irisshaders.iris.gl.uniform.UniformUpdateFrequency.CUSTOM;

// https://github.com/IrisShaders/Iris/pull/3536
public final class ChangingRealtimeSettingUniform {
    private static boolean changed;

    private ChangingRealtimeSettingUniform() {}

    public static void setChanged(boolean value) {
        changed = value;
    }

    static void register(UniformBackports<UniformHolder> backports) {
        backports.add("isChangingRealtimeSetting", (uniforms, name) ->
                uniforms.uniform1b(CUSTOM, name, ChangingRealtimeSettingUniform::isChanging));
    }

    private static boolean isChanging() {
        boolean changing = changed || isDraggingRealtimeSlider();
        changed = false;

        return changing;
    }

    private static boolean isDraggingRealtimeSlider() {
        //? if >=26.3 {
        return Minecraft.getInstance().gui.screen() instanceof ShaderPackScreen screen
                && ((ShaderPackScreenAccessor) screen).irisAdditions$getDraggedButton() != null;
        //?} else if >=26.2 {
        /*return Minecraft.getInstance().gui.screen() instanceof RealtimeScreen screen && screen.irisAdditions$isDraggingRealtimeSlider();
        *///?} else {
        /*return Minecraft.getInstance().screen instanceof RealtimeScreen screen && screen.irisAdditions$isDraggingRealtimeSlider();
        *///?}
    }
}
