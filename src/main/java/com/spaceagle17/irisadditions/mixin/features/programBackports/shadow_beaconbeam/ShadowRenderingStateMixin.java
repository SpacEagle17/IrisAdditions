package com.spaceagle17.irisadditions.mixin.features.programBackports.shadow_beaconbeam;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.programs.BeaconBeamShadow;
import net.irisshaders.iris.shadows.ShadowRenderingState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Adapted from Iris (LGPL-3.0), changed for IrisAdditions in 2027. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3475
@Mixin(value = ShadowRenderingState.class, remap = false)
public abstract class ShadowRenderingStateMixin {
    @ModifyReturnValue(method = "areShadowsCurrentlyBeingRendered", at = @At("RETURN"))
    private static boolean irisAdditions$keepBeaconBeam(boolean original) {
        if (!BeaconBeamShadow.keepBeam) return original;

        BeaconBeamShadow.keepBeam = false;
        return false;
    }
}
