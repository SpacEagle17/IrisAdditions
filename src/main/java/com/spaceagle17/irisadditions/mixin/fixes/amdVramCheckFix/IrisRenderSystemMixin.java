package com.spaceagle17.irisadditions.mixin.fixes.amdVramCheckFix;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.gl.IrisRenderSystem;
import org.lwjgl.opengl.ATIMeminfo;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL32C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris by LordChrom (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3382
@Mixin(value = IrisRenderSystem.class, remap = false)
public abstract class IrisRenderSystemMixin {
    @ModifyReturnValue(method = "getVRAM", at = @At("RETURN"))
    private static long irisAdditions$readAmdVideoMemory(long original) {
        if (Fixes.AMD_VRAM_CHECK.isEnabled() && GL.getCapabilities().GL_ATI_meminfo) {
            int[] params = new int[4];
            GL32C.glGetIntegerv(ATIMeminfo.GL_TEXTURE_FREE_MEMORY_ATI, params);
            return Math.max(params[1], params[3]) * 1024L;
        }
        return original;
    }
}
