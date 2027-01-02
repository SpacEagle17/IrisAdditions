package com.spaceagle17.irisadditions.core.feature;

import com.spaceagle17.irisadditions.core.Mods;

// Bug fixes
public final class Fixes {
    public static final FeatureGroup GROUP = new FeatureGroup("fixes");

    // https://github.com/IrisShaders/Iris/commit/f127f610efa0a50f8f6fca45e608478e7286f85c
    public static final Feature HIDE_GUI_MENU_JUMP = GROUP.register("hideGUIMenuJumpFix",
            "Stops the shader settings from jumping back to the main screen when hiding the GUI after applying changes.",
            false)
            .includedSince(Mods.IRIS, "1.12.1");

    // https://github.com/IrisShaders/Iris/pull/3600
    public static final Feature DH_LOD_DEPTH = GROUP.register("dhLodDepthFix",
            "Fixes Distant Horizons terrain drawing over nearby blocks",
            false)
            .requiresMod(Mods.DISTANT_HORIZONS, "2.0.0")
            .includedSince(Mods.IRIS, "1.12.6");

    // https://github.com/IrisShaders/Iris/pull/3607
    //? if >=26.1 {
    public static final Feature DH_TEXTURE_OUTLINE = GROUP.register("dhTextureOutlineFix",
            "Fixes broken outlines on some blocks with Distant Horizons.",
            false)
            .requiresMod(Mods.DISTANT_HORIZONS, "3.3.0")
            .needsRestart();
    //?}

    // Thanks to GeForceLegend for finding this bug fix! https://github.com/IrisShaders/Iris/pull/3246
    public static final Feature AT_MID_BLOCK_HIGH_COORDINATES = GROUP.register("atMidBlockHighCoordinatesFix",
            "Fixes the shader attribute at_midBlock breaking at high coordinates. Changing this needs the shaders and chunks to be reloaded.",
            true)
            .inEuphoriaPatcherSince("1.10.0")
            .includedSince(Mods.IRIS, "1.11.3")
            .shaderDefine("IRIS_ADDITIONS_AT_MIDBLOCK_FIX")
            // Complementary already checks this one. Left out of the docs on purpose, shaders should use ours
            .shaderDefine("EUPHORIA_PATCHES_AT_MIDBLOCK_FIX");

    // https://github.com/IrisShaders/Iris/pull/3329
    // Every Iris release for 26.2 and newer has it
    //? if <26.2 {
    /*public static final Feature AT_MID_BLOCK_LIGHT_LEVEL = GROUP.register("atMidBlockLightLevelFix",
            "Fixes blocks drawn outside of chunks, such as ones from mods, having a light level of 1 in at_midBlock.w. Changing this needs the game to be restarted.",
            false)
            //? if >=26.1 {
            .includedSince(Mods.IRIS, "1.11.4")
            //?}
            .needsRestart();
    *///?}

    // https://github.com/IrisShaders/Iris/commit/17f4ba6ca7f637b6313f56fb3c42b21aae13bf38
    public static final Feature SELECTED_PACK_CENTERED = GROUP.register("selectedPackCenteredFix",
            "Shows the selected shader pack in the middle of the shader pack list when opening it.",
            false)
            // Iris on 1.21.1 fixed it in 1.8.14
            //? if <1.21.2 {
            /*.includedSince(Mods.IRIS, "1.8.14");
            *///?} else {
            .includedSince(Mods.IRIS, "1.11.2");
            //?}

    // https://github.com/IrisShaders/Iris/pull/3413
    public static final Feature ID_MAP_EMPTY_ENTRY = GROUP.register("idMapEmptyEntryFix",
            "Stops empty values in the properties files from counting as entries, which spams the log with duplicate warnings in debug mode. Changing this needs the shaders to be reloaded.",
            false)
            .includedSince(Mods.IRIS, "1.12.1");

    // 1.21.2-1.21.5 the button is draw late enough that it fades away
    //? if >=1.21.2 <1.21.6 {
    /*public static final Feature HIDE_GUI_BUTTON_FADE = GROUP.register("hideGUIButtonFadeFix",
            "Stops the hide GUI button from fading away in the shader settings screen.", false);
    *///?}

    //? if >=1.21.6 {
    // https://github.com/IrisShaders/Iris/pull/3535
    public static final Feature HIDE_GUI_BACKGROUND = GROUP.register("hideGUIBackgroundFix",
            "Removes the dark background which stays when hiding the GUI in the shader settings screen.", false)
            .includedSince(Mods.IRIS, "1.12.5");
    //?}

    // https://github.com/IrisShaders/Iris/commit/c00471baff637f81e3eb0f5f028da19ab2cc3ef3
    // Minecraft 1.21.9 draws the sun and moon right away again, like before 1.21.4
    //? if >=1.21.4 <=1.21.8 {
    /*public static final Feature SKY_RENDER_STAGE = GROUP.register("skyRenderStageFix",
            "Fixes the sun and sunset renderstages being wrongly assigned to the moon one. Changing this needs the shaders to be reloaded.",
            false)
            .includedSince(Mods.IRIS, "1.9.2")
            .shaderDefine("IRIS_ADDITIONS_SKY_RENDER_STAGE_FIX");
    *///?}

    //? if >=1.21.4 <=1.21.11 {
    /*public static final Feature RAIN_RENDER_STAGE = GROUP.register("rainRenderStageFix",
            "Fixes the rain and snow renderstage being wrongly assigned to the world border one.",
            false)
            .shaderDefine("IRIS_ADDITIONS_RAIN_RENDER_STAGE_FIX");
    *///?}

    // https://github.com/IrisShaders/Iris/pull/2941
    // Only wrong since Minecraft 1.21.5, and every Iris release for 26.1 and newer has the fix
    //? if >=1.21.5 <=1.21.11 {
    /*public static final Feature HORIZON_PERFORMANCE = GROUP.register("horizonPerformanceFix",
            "Fixes a big FPS loss from drawing the sky with shaders. Changing this needs the shaders to be reloaded.",
            false)
            // Each Minecraft version got the fix in another Iris version
            //? if <1.21.6 {
            /^.includedSince(Mods.IRIS, "1.8.12");
            ^///?} else if <1.21.11 {
            /^.includedSince(Mods.IRIS, "1.9.7");
            ^///?} else {
            .includedSince(Mods.IRIS, "1.10.3");
            //?}
    *///?}

    // https://github.com/IrisShaders/Iris/pull/3403
    //? if >=1.21 <1.21.2 {
    /*public static final Feature SHADOW_BLOCK_ENTITIES = GROUP.register("shadowBlockEntitiesFix",
            "Fixes block entities such as chests, signs and banners casting no shadows.",
            false)
            .requiresMod(Mods.IRIS, "1.8.13")
            .includedSince(Mods.IRIS, "1.8.15");
    *///?}

    // https://github.com/IrisShaders/Iris/pull/2857
    //? if <=1.21.10 {
    /*public static final Feature FOLDER_PACK_CHECK = GROUP.register("folderPackCheckFix",
            "Checks folder shader packs for their shaders folder right away instead of searching all of their files, which is slow for large ones.",
            false)
            //? if >=1.21.9 {
            .includedSince(Mods.IRIS, "1.9.7")
            //?}
            ;
    *///?}

    public static final Feature CUSTOM_UNIFORM_LOG = GROUP.register("customUniformLogFix",
            "Shows one short warning line in the log for a custom uniform the shader pack can't use, instead of a long stack trace. For example for biomes of newer Minecraft versions.",
            false);

    // https://github.com/IrisShaders/Iris/pull/3382
    public static final Feature AMD_VRAM_CHECK = GROUP.register("amdVramCheckFix",
            "Fixes some shader packs not loading on AMD integrated graphics on Linux, because too little VRAM was detected. Changing this needs the shaders to be reloaded.",
            false)
            //? if >=26.3 {
            .includedSince(Mods.IRIS, "1.11.7")
            //?}
            ;

    // https://github.com/IrisShaders/Iris/pull/3394
    //? if <=26.2 {
    /*public static final Feature DH_WATER_CULLING = GROUP.register("dhWaterCullingFix",
            "Fixes water having weird occasional different shaded squares with Distant Horizons and Shaders",
            false)
            .requiresMod(Mods.DISTANT_HORIZONS, "2.0.0");
    *///?}

    // https://github.com/IrisShaders/Iris/pull/3059
    //? if <=1.21.11 {
    /*public static final Feature HELD_LIGHT_LEVEL = GROUP.register("heldLightLevelFix",
            "Fixes held blocks with a lowered light level in the blockstate, such as light blocks, counting as full brightness in shaders.",
            false)
            //? if >=1.21 <1.21.2 {
            /^.includedSince(Mods.IRIS, "1.8.14")
            ^///?}
            ;
    *///?}

    // https://github.com/IrisShaders/Iris/commit/9899fb9ba454c6141f96b919cdd6ecd770fff713
    //? if <1.20.5 {
    /*public static final Feature BLOCK_ATLAS_MIPMAPS = GROUP.register("blockAtlasMipmapsFix",
            "Fixes holding a translucent block, such as stained glass, changing how shaders read the block textures.",
            false);
    *///?}

    // Indium cancels ItemRenderer.render for modded item models, which skips the reset of the item id by Iris
    //? if <1.21.2 {
    /*public static final Feature STALE_ITEM_ID = GROUP.register("staleItemIdFix",
            "Fixes entities getting a stale item ID, which happens with mods that render items through the Fabric Rendering API, from Indium or Sodium.",
            false);
    *///?}

    // https://github.com/IrisShaders/Iris/issues/3236
    //? if >=1.21 <1.21.2 {
    /*public static final Feature VANILLA_CLOUDS = GROUP.register("vanillaCloudsFix",
            "Fixes vanilla clouds not showing with shaders.",
            false)
            .requiresMod(Mods.IRIS, "1.8.14");
    *///?}

    // https://github.com/IrisShaders/Iris/commit/08a344bc0fc48722b4b13a3d5a3ae45b9f88ea0b
    // Only the 26.2 releases lack this and the next one, Iris never updates 26.2 again
    //? if >=26.2 <26.3 {
    /*public static final Feature CENTER_DEPTH_SMOOTH = GROUP.register("centerDepthSmoothFix",
            "Fixes centerDepthSmooth being reversed, which breaks effects such as depth of field. Changing this needs the shaders to be reloaded.",
            false)
            .shaderDefine("IRIS_ADDITIONS_CENTER_DEPTH_SMOOTH_FIX");

    // https://github.com/IrisShaders/Iris/commit/f9854483542fa2c002b0f8016a227345c8674494
    public static final Feature CUSTOM_DEPTH_TEXTURE = GROUP.register("customDepthTextureFix",
            "Fixes shader pack textures which replace a depth texture being changed when read. Changing this needs the game to be restarted.",
            false)
            .needsRestart();
    *///?}

    // One setting for all fixes of crashes with shader packs, add new ones to it
    //? if <1.20.5 {
    /*public static final Feature SHADER_PACK_CRASH = GROUP.register("shaderPackCrashFix",
            "Fixes some shader packs crashing the game while loading. Changing this needs the shaders to be reloaded.",
            false);
    *///?}

    // https://github.com/IrisShaders/Iris/commit/25e3bc179
    //? if <1.20.5 {
    /*public static final Feature MID_TEX_COORD = GROUP.register("midTexCoordFix",
            "Fixes blocks turning invisible or showing wrong textures with some shader packs. Changing this needs the shaders to be reloaded.",
            false)
            .shaderDefine("IRIS_ADDITIONS_MID_TEX_COORD_FIX");
    *///?}

    private Fixes() {}
}
