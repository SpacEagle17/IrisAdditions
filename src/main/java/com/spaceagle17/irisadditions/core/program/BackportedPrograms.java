package com.spaceagle17.irisadditions.core.program;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.backport.Backports;
import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.feature.Features;

// Shader programs of newer Iris versions, by the names of their files
public final class BackportedPrograms extends Backports {
    public static final BackportedPrograms INSTANCE = new BackportedPrograms();

    private BackportedPrograms() {
        super("IRIS_ADDITIONS_PROGRAM_", "features.programBackports.");
        // Use the same condition as on the mixin

        //? if <1.20.5 {
        /*for (String name : new String[]{"shadow_solid", "shadow_cutout", "shadow_water", "shadow_entities", "shadow_block"}) {
            add(name);
        }
        *///?}

        //? if forge {
        /*add("gbuffers_lightning");
        add("dh_generic");
        *///?}

        //? if >=1.21.2 <=1.21.11 {
        /*add("gbuffers_block_translucent");
        *///?}

        for (String name : new String[]{"gbuffers_energy_swirl", "shadow_energy_swirl", "shadow_beaconbeam"}) {
            add(name).includedSince(Mods.IRIS, "1.12.6");
        }
    }

    @Override
    protected Feature setting() {
        return Features.PROGRAM_BACKPORTS;
    }
}
