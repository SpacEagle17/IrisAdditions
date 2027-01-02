package com.spaceagle17.irisadditions.core.feature;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.program.BackportedPrograms;
import com.spaceagle17.irisadditions.core.uniform.BackportedUniforms;

// New and backported features
public final class Features {
    public static final FeatureGroup GROUP = new FeatureGroup("features");

    // Every Iris release for 26.3 has the textures, and Distant Horizons 3.4.0 there goes with Iris 1.12 which has the models
    //? if <=26.2 {
    /*// https://github.com/IrisShaders/Iris/commit/5b89e916bf228b202e8b8b26df6742149be3b954
    // Distant Horizons has textures since 3.2.0, but only gives access to them since 3.3.0
    public static final Feature DISTANT_HORIZONS_TEXTURES = GROUP.register("distantHorizonsTexturesSupport",
            "Lets shaders use block textures on Distant Horizons terrain. Needs Distant Horizons 3.3.0 or newer. Changing this needs the shaders to be reloaded.",
            false)
            .includedSince(Mods.IRIS, "1.11.4")
            .requiresMod(Mods.DISTANT_HORIZONS, "3.3.0")
            .definesOnlyWith("DISTANT_HORIZONS")
            // The define of newer Iris, so shaders which check it just work
            .shaderDefine("DISTANT_HORIZONS_TEXTURES");

    // https://github.com/IrisShaders/Iris/commit/e2e55d6c004afa29d3504b47102dd7a3d361dc72
    // https://github.com/IrisShaders/Iris/commit/6244c84e2afaac5d321dcc0ede3793a2e37f61fb
    // https://github.com/IrisShaders/Iris/commit/40ce065d3791c50ba14cafcab99ffa84a14da720
    public static final Feature DISTANT_HORIZONS_MODELS = GROUP.register("distantHorizonsModelsSupport",
            "Lets Distant Horizons show the real shapes of blocks such as plants and fences, with shaders which use its block textures. Needs Distant Horizons 3.4.0 or newer.",
            false)
            .includedSince(Mods.IRIS, "1.12.1")
            .requiresMod(Mods.DISTANT_HORIZONS, "3.4.0");

    // https://github.com/IrisShaders/Iris/pull/3577
    public static final Feature DISTANT_HORIZONS_BLOCK_IDS = GROUP.register("distantHorizonsBlockIdsSupport",
            "Lets shaders tell which block Distant Horizons terrain is made of, and which render pass it is in. Needs Distant Horizons 3.5.0 or newer. Changing this needs the shaders to be reloaded.",
            false)
            .requiresMod(Mods.DISTANT_HORIZONS, "3.4.2")
            .definesOnlyWith("DISTANT_HORIZONS")
            .shaderDefine("DISTANT_HORIZONS_EXTENDED_DATA")
            .shaderDefine("DH_RENDER_PASS_OPAQUE", "0")
            .shaderDefine("DH_RENDER_PASS_OPAQUE_WITHOUT_SSAO", "1")
            .shaderDefine("DH_RENDER_PASS_TRANSPARENT", "2");
    *///?}

    // borrowed from EP mod lol
    public static final Feature DROP_SETTINGS_IN_SELECTION_SCREEN = GROUP.register("dropSettingsInSelectionScreen",
            "Lets you drop a shader settings file onto the shader pack list, to import it into the active shader pack.",
            true)
            .inEuphoriaPatcherSince("1.10.0");

    // borrowed from EP mod as well :)
    public static final Feature SHADER_SETTINGS_IN_SCREENSHOTS = GROUP.register("shaderSettingsInScreenshots",
            "Invisibly saves the settings of the active shader pack in the screenshots you take. Dropping such a screenshot onto the shader pack screen imports them again.",
            true)
            .inEuphoriaPatcherSince("1.10.0");

    // https://github.com/IrisShaders/Iris/pull/3525
    public static final Feature SCROLLING_PACK_NAMES = GROUP.register("scrollingPackNames",
            "Scrolls shaderpack names which are too long for the list, instead of cutting them off.", false)
            .includedSince(Mods.IRIS, "1.12.5");

    // Iris has this itself since Minecraft 1.20.5 and never backported it
    //? if <1.20.5 {
    /*public static final Feature HIDE_GUI_KEYBIND = GROUP.register("hideGUIKeybind",
            "Lets F1 hide and show the GUI of the shader pack screen, like its button does.", false);
    *///?}

    // https://github.com/IrisShaders/Iris/commit/b3d90097e2d78dfd0bd9c2094063bbf3881085c7
    // https://github.com/IrisShaders/Iris/commit/6a7223b03cac0f9c3d65d9f0650cb02df99bf505
    //? if <1.20.5 {
    /*public static final Feature SKY_AND_WEATHER_PROPERTIES = GROUP.register("skyAndWeatherProperties",
            "Lets shaders turn off the sky, stars, rain and snow, like in newer Iris",
            false)
            .shaderDefine("IRIS_FEATURE_CAN_DISABLE_WEATHER");
    *///?}

    // https://github.com/IrisShaders/Iris/commit/67e291c518cd3bd7b6393bb9a00c60c8f64d6e42
    // Every Iris release for 26.1 and newer has it
    //? if <=1.21.11 {
    /*public static final Feature SHORTER_HOVER_TIME = GROUP.register("shorterHoverTime",
            "Shows the description of a shader setting after hovering over it for half as long.", false)
            // Only Iris for 1.21.11 got this, older Minecraft versions have lower Iris versions
            .includedSince(Mods.IRIS, "1.10.6");
    *///?}

    // https://github.com/IrisShaders/Iris/pull/3082
    //? if >=1.21.9 <=26.2 {
    /*public static final Feature CLAMPED_END_FLASH_ANGLE = GROUP.register("clampedEndFlashAngle",
            "Keeps the End flash at least 5 degrees above the horizon with shaders, so its shadows stay stable.", false)
            .includedSince(Mods.IRIS, "1.11.2");
    *///?}

    // https://github.com/IrisShaders/Iris/pull/3555
    public static final Feature DH_CLOUD_RENDER_STAGE = GROUP.register("dhCloudRenderStage",
            "Lets shaders recognise Distant Horizons clouds by the cloud renderStage, like in newer Iris. Changing this needs the shaders to be reloaded.",
            false)
            .requiresMod(Mods.DISTANT_HORIZONS, "2.3.0")
            .includedSince(Mods.IRIS, "1.12.5")
            .shaderDefine("IRIS_ADDITIONS_DH_CLOUD_RENDER_STAGE");

    // https://github.com/IrisShaders/Iris/pull/3487
    // https://github.com/IrisShaders/Iris/pull/3555
    public static final Feature PARTICLE_PROPERTIES = GROUP.register("particleProperties",
            "Lets shaders recognise particles and weather by the IDs in their particle.properties, like in newer Iris. Changing this needs the game to be restarted.",
            false)
            .includedSince(Mods.IRIS, "1.12.5")
            .needsRestart()
            .shaderDefine("IRIS_PARTICLE_PROPERTIES_SUPPORT");

    // Every Iris release for 26.1 and newer has both limits
    //? if <=1.21.11 {
    /*// https://github.com/IrisShaders/Iris/commit/b7c084d24c542a1f2c9982ed75fd6225ef471af3
    public static final Feature MORE_COLOR_BUFFERS = GROUP.register("moreColorBuffers",
            "Lets shaders use 32 colortex's instead of 16. Changing this needs the game to be restarted.", false)
            .includedSince(Mods.IRIS, "1.10.5")
            .needsRestart()
            // The define of newer Iris, so shaders which check it just work
            .shaderDefine("MAX_COLOR_BUFFERS", "32");

    // https://github.com/IrisShaders/Iris/commit/aaafb02916b7bf27276c10d76d739e3ee473a6b2
    public static final Feature MORE_STORAGE_BUFFERS = GROUP.register("moreStorageBuffers",
            "Lets shaders use 12 SSBOs instead of 8. Changing this needs the shaders to be reloaded.",
            false)
            .includedSince(Mods.IRIS, "1.10.5");
    *///?}

    // https://github.com/IrisShaders/Iris/commit/01bce9566cf7a4a10b4828a0998b67f58c1f3598
    // https://github.com/IrisShaders/Iris/commit/f067d7c315058518021aff3ae577cc3601d0dd77
    // https://github.com/IrisShaders/Iris/commit/c56c41e7df8d9a52f2cfed7e534af999fb03ba4d
    // Only Oculus
    //? if forge {
    /*public static final Feature BLOCK_TAG_SUPPORT = GROUP.register("blockTagSupport",
            "Lets shaders refer to whole groups of blocks, such as all leaves, like in newer Iris. Changing this needs the shaders to be reloaded.",
            false)
            .requiresMod(Mods.OCULUS, "1.8.0")
            .shaderDefine("IRIS_TAG_SUPPORT", "2");
    *///?}

    //? if <=26.2 {
    /*// https://github.com/IrisShaders/Iris/pull/3463
    public static final Feature REALTIME_SETTINGS = GROUP.register("realtimeSettings",
            "Lets the shader settings listed in the realtime.properties of a shaderpack change without reloading the shaders. Changing this needs the shaders to be reloaded.",
            false)
            .includedSince(Mods.IRIS, "1.12.1");
    *///?}

    // Which versions get a uniform is decided per uniform, see BackportedUniforms
    public static final Feature UNIFORM_BACKPORTS = GROUP.register("uniformBackports",
            "Adds shader uniforms of newer Iris versions. Changing this needs the shaders to be reloaded.", false)
            .includedWhen(BackportedUniforms.INSTANCE::allIncluded);

    // Which versions get an entity ID is decided per ID, see BackportedEntityIds
    public static final Feature ENTITY_ID_BACKPORTS = GROUP.register("entityIdBackports",
            "Lets shaders recognise more things, such as name tags or the death rays of the Ender Dragon. Changing this needs the shaders to be reloaded.",
            false)
            .shaderDefine("IRIS_ADDITIONS_ENTITY_ID_BACKPORTS");

    // Which versions get a program is decided per program, see BackportedPrograms
    // https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
    // https://github.com/IrisShaders/Iris/commit/e67ca5a310d936406d234289cd791a0be762f5c2
    // https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
    // https://github.com/IrisShaders/Iris/commit/74aba8ae151b76ec2a5b7de7e9307f13e04d5667
    // https://github.com/IrisShaders/Iris/commit/058d8326852f68420951425eb1946dd32135df4d
    // https://github.com/IrisShaders/Iris/pull/3475
    public static final Feature PROGRAM_BACKPORTS = GROUP.register("programBackports",
            "Adds shader programs of newer Iris versions. Changing this needs the shaders to be reloaded.",
            false)
            //? if forge {
            /*.requiresMod(Mods.OCULUS, "1.8.0")
            *///?} else {
            .requiresMod(Mods.IRIS, "1.7.2")
            //?}
            .includedWhen(BackportedPrograms.INSTANCE::allIncluded)
            .shaderDefine("IRIS_ADDITIONS_PROGRAM_BACKPORTS");

    // From 26.3 on Iris compiles another way
    //? if <26.3 {
    /*public static final Feature PARALLEL_SHADER_COMPILE = GROUP.register("parallelShaderCompile",
            "Much faster first load on AMD, and faster reloads on 1.20.1. Reload shaders to apply.",
            false)
            //? if >=1.21.5 <1.21.6 {
            /^// Iris 1.8.9 and 1.8.10 still link right after compiling, delaying that there breaks every pack
            .requiresMod(Mods.IRIS, "1.8.11")
            ^///?}
            // Emberlens does this itself
            .includedWhen(() -> Features.class.getClassLoader().getResource("net/irisshaders/iris/pipeline/PipelineWarmer.class") != null);
    *///?}

    private Features() {}
}
