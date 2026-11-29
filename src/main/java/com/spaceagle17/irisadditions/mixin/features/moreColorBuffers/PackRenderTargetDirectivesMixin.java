package com.spaceagle17.irisadditions.mixin.features.moreColorBuffers;

//? if <=1.21.11 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;
import net.irisshaders.iris.shaderpack.properties.PackRenderTargetDirectives;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/b7c084d24c542a1f2c9982ed75fd6225ef471af3
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = PackRenderTargetDirectives.class, remap = false)
public abstract class PackRenderTargetDirectivesMixin {
    @Mutable
    @Shadow
    @Final
    private static Set<Integer> BASELINE_SUPPORTED_RENDER_TARGETS;

    @Unique
    private static boolean irisAdditions$countLogged;

    // Only add
    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "CONSTANT", args = "intValue=16"))
    private static int irisAdditions$raiseColorBufferCount(int count) {
        int raised = Features.MORE_COLOR_BUFFERS.isEnabled() ? Math.max(count, 32) : count;
        if (!irisAdditions$countLogged) {
            irisAdditions$countLogged = true;
            irisAdditions$debugLog(raised > count
                    ? "Extended colortex amount from " + count + " to " + raised
                    : "Leaving the colortex amount at " + count);
        }
        return raised;
    }

    // Hotwire adding this mod to a running game runs this again, but not the change above
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void irisAdditions$addMissingColorBuffers(CallbackInfo ci) {
        if (!Features.MORE_COLOR_BUFFERS.isEnabled() || BASELINE_SUPPORTED_RENDER_TARGETS.size() >= 32) return;

        // Iris keeps this set, so it must be a JDK class
        Set<Integer> targets = new LinkedHashSet<>(BASELINE_SUPPORTED_RENDER_TARGETS);
        for (int i = 0; i < 32; i++) targets.add(i);
        BASELINE_SUPPORTED_RENDER_TARGETS = Collections.unmodifiableSet(targets);
        irisAdditions$debugLog("Added the missing colortex numbers up to 32");
    }

    @Unique
    private static void irisAdditions$debugLog(String message) {
        Log.debug("[PackRenderTargetDirectivesMixin] " + message);
    }
}
*///?}
