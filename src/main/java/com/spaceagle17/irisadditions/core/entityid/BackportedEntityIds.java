package com.spaceagle17.irisadditions.core.entityid;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.backport.Backports;
import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.feature.Features;

// Hardcoded entity IDs which only some Iris versions have, or none at all
public final class BackportedEntityIds extends Backports {
    public static final BackportedEntityIds INSTANCE = new BackportedEntityIds();

    private BackportedEntityIds() {
        super("IRIS_ADDITIONS_ENTITY_ID_", "features.entityIdBackports.");
        // Use the same condition as on the mixin

        //? if <1.20.5 {
        /*// Iris has these since 1.21, Oculus none of them
        add("current_player");
        var endCrystalBeam = add("end_crystal_beam").includedSince(Mods.IRIS, "1.7.1");
        add("name_tag").includedSince(Mods.IRIS, "1.7.2");
        *///?}

        //? if forge {
        /*endCrystalBeam.includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        *///?}

        // Iris does not apply these on the following versions
        //? if >=1.21.9 <=1.21.11 {
        /*add("name_tag");
        *///?}
        //? if >=26.3 {
        add("name_tag").includedSince(Mods.IRIS, "1.12.3");
        //?}
        //? if >=1.21.9 {
        add("entity_shadow");
        //?}

        // Only Euphoria Patcher has this one
        //? if <26.3 {
        /*add("dragon_death_rays").includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        *///?} else {
        add("dragon_death_rays").includedSince(Mods.EUPHORIA_PATCHER, "1.10.2");
        //?}
    }

    @Override
    protected Feature setting() {
        return Features.ENTITY_ID_BACKPORTS;
    }
}
