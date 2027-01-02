package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.backport.Backports;
import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.feature.Features;

public final class BackportedUniforms extends Backports {
    public static final BackportedUniforms INSTANCE = new BackportedUniforms();

    private BackportedUniforms() {
        super("IRIS_ADDITIONS_UNIFORM_", "uniforms.");
        // Use the same condition as in ShaderUniforms

        add("isChangingRealtimeSetting").includedSince(Mods.IRIS, "1.12.5");

        //? if <1.21.6 {
        /*add("heavyFog");
        *///?}

        //? if <=1.21.11 {
        /*for (String name : new String[]{"feetInWater", "inSwimmingAnimation", "isElytraFlying", "isRiding",
                "vehicleInWater", "vehicleId", "vehicleLookVector", "relativeVehiclePosition"}) {
            add(name).includedSince(Mods.IRIS, "1.10.4");
        }
        add("textureReloadCount").includedSince(Mods.IRIS, "1.10.7");
        add("gtextureId").includedSince(Mods.IRIS, "1.10.7");
        *///?}

        //? if <26.3 {
        /*add("glintAlpha");
        *///?}

        //? if >=1.21.2 <1.21.11 {
        /*add("seaLevel").includedSince(Mods.IRIS, "1.9.4");
        *///?}

        //? if forge {
        /*add("constantMood");
        add("currentSelectedBlockId");
        add("currentSelectedBlockPos");
        *///?}
    }

    @Override
    protected Feature setting() {
        return Features.UNIFORM_BACKPORTS;
    }

    @Override
    public boolean allowsMixin(String mixinName) {
        // Shared by all uniforms
        if (mixinName.equals("uniforms.CommonUniformsMixin")) return !allIncluded();

        return super.allowsMixin(mixinName);
    }
}
