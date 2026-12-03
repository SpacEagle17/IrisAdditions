package com.spaceagle17.irisadditions.entityids;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.entityid.EntityIdBackports;

public final class ShaderEntityIds {
    private static final EntityIdBackports BACKPORTS = new EntityIdBackports();

    public static final EntityIdOverride CURRENT_PLAYER = new EntityIdOverride(BACKPORTS, "current_player");
    public static final EntityIdOverride END_CRYSTAL_BEAM = new EntityIdOverride(BACKPORTS, "end_crystal_beam");
    public static final EntityIdOverride NAME_TAG = new EntityIdOverride(BACKPORTS, "name_tag");
    public static final EntityIdOverride ENTITY_SHADOW = new EntityIdOverride(BACKPORTS, "entity_shadow");
    public static final EntityIdOverride DRAGON_DEATH_RAYS = new EntityIdOverride(BACKPORTS, "dragon_death_rays");

    static {
        // Use the same condition as on the mixin

        //? if <1.20.5 {
        /*// Iris has these since 1.21, Oculus none of them
        BACKPORTS.add("current_player");
        var endCrystalBeam = BACKPORTS.add("end_crystal_beam").includedSince(Mods.IRIS, "1.7.1");
        BACKPORTS.add("name_tag").includedSince(Mods.IRIS, "1.7.2");
        *///?}

        //? if forge {
        /*endCrystalBeam.includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        *///?}

        // Iris does not apply these on the following versions
        //? if >=1.21.9 <=1.21.11 {
        /*BACKPORTS.add("name_tag");
        *///?}
        //? if >=26.3 {
        BACKPORTS.add("name_tag").includedSince(Mods.IRIS, "1.12.3");
        //?}
        //? if >=1.21.9 {
        BACKPORTS.add("entity_shadow");
        //?}

        // Only Euphoria Patcher has this one
        //? if <26.3 {
        /*BACKPORTS.add("dragon_death_rays").includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        *///?} else {
        BACKPORTS.add("dragon_death_rays").includedSince(Mods.EUPHORIA_PATCHER, "1.10.2");
        //?}
    }

    private ShaderEntityIds() {}
}
