package com.spaceagle17.irisadditions.distanthorizons;

import com.spaceagle17.irisadditions.core.Mods;
//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.compat.dh.DHCompatInternal;
*///?}

public final class DHNewVertexFormat {
    //? if <=26.2 {
    /*public static volatile int renderPass;
    public static volatile int detailLevel;
    *///?}

    private DHNewVertexFormat() {}

    // From this version on the GL renderer of Distant Horizons no longer reads the models of the old vertex formats,
    // but one entry per quad. Its development builds for 3.5.0 are named 3.4.2
    public static boolean isSupportedByDH() {
        return Mods.isModAtLeast(Mods.DISTANT_HORIZONS, "3.4.2");
    }

    //? if <=26.2 {
    /*// With only textures turned on, shaders keep reading the format Distant Horizons picks itself
    public static boolean isUsed() {
        return isSupportedByDH() && (Features.DISTANT_HORIZONS_BLOCK_IDS.isEnabled() || Features.DISTANT_HORIZONS_MODELS.isEnabled());
    }

    // Null unless all Distant Horizons programs of Iris read the new format. The programs decide and not the settings,
    // which can change before the shaders are reloaded. Also asked by the LOD building threads, so this only reads
    public static Object solidProgramReadingNewFormat() {
        DHCompatInternal internal = DHUtils.compat();
        if (internal == null) return null;
        Object solid = internal.getSolidShader();
        Object translucent = internal.getTranslucentShader();
        Object shadow = internal.getShadowShader();
        boolean all = readsNewFormat(solid) && (translucent == null || readsNewFormat(translucent))
                && (shadow == null || readsNewFormat(shadow));
        return all ? solid : null;
    }

    private static boolean readsNewFormat(Object program) {
        return program instanceof DHNewVertexFormatProgram format && format.irisAdditions$readsNewFormat();
    }
    *///?}
}
