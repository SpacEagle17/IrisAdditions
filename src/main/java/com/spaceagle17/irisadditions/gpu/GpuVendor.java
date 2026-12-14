package com.spaceagle17.irisadditions.gpu;

//? if <1.21.5 {
/*import com.mojang.blaze3d.platform.GlUtil;
*///?} else {
import com.mojang.blaze3d.systems.RenderSystem;
//?}

public enum GpuVendor {
    AMD, NVIDIA, INTEL, OTHER;

    // Only call once the renderer is up
    public static GpuVendor current() {
        //? if >=26.2 {
        return fromName(RenderSystem.getDevice().getDeviceInfo().vendorName());
        //?} else if >=1.21.5 {
        /*return fromName(RenderSystem.getDevice().getVendor());
        *///?} else {
        /*return fromName(GlUtil.getVendor());
        *///?}
    }

    static GpuVendor fromName(String name) {
        if (name.contains("AMD") || name.contains("ATI")) return AMD;
        if (name.contains("NVIDIA")) return NVIDIA;
        if (name.contains("Intel")) return INTEL;
        return OTHER;
    }
}
