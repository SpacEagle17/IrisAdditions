package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.Versions;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Kept apart from the uniforms, which use Iris classes, so that the config can check them without Iris
public final class BackportedUniforms {
    private static final Map<String, String> SINCE = new LinkedHashMap<>();

    static {
        // Use the same condition as in ShaderUniforms

        add("isChangingRealtimeSetting", "1.12.5");

        //? if <1.21.6 {
        /*add("heavyFog");
        *///?}

        //? if <=1.21.11 {
        /*for (String name : new String[]{"feetInWater", "inSwimmingAnimation", "isElytraFlying", "isRiding",
                "vehicleInWater", "vehicleId", "vehicleLookVector", "relativeVehiclePosition"}) {
            add(name, "1.10.4");
        }
        add("textureReloadCount", "1.10.7");
        add("gtextureId", "1.10.7");
        *///?}

        //? if <26.3 {
        /*add("glintAlpha");
        *///?}

        //? if >=1.21.2 <1.21.11 {
        /*add("seaLevel", "1.9.4");
        *///?}

        //? if forge {
        /*add("constantMood");
        add("currentSelectedBlockId");
        add("currentSelectedBlockPos");
        *///?}
    }

    private BackportedUniforms() {}

    // No Iris for this Minecraft version has it
    @SuppressWarnings("unused")
    private static void add(String name) {
        SINCE.put(name, null);
    }

    @SuppressWarnings("unused")
    private static void add(String name, String includedSinceIris) {
        if (Versions.toNumber(includedSinceIris).isEmpty()) {
            throw new IllegalArgumentException("Not a version for " + name + ": " + includedSinceIris);
        }
        SINCE.put(name, includedSinceIris);
    }

    static Map<String, String> all() {
        return Collections.unmodifiableMap(SINCE);
    }

    static boolean isInIris(String includedSinceIris) {
        return includedSinceIris != null && Mods.isModAtLeast(Mods.IRIS, includedSinceIris);
    }

    // Also true if there are none on this Minecraft version
    public static boolean allInIris() {
        return SINCE.values().stream().allMatch(BackportedUniforms::isInIris);
    }

    // mixin.uniforms.<name> only feeds that uniform. The ones directly in mixin.uniforms are shared, also with fixes
    public static boolean allowsMixin(String mixinName) {
        if (mixinName.equals("uniforms.CommonUniformsMixin")) return !allInIris();

        String[] parts = mixinName.split("\\.");
        return parts.length < 3 || !parts[0].equals("uniforms") || !isInIris(SINCE.get(parts[1]));
    }
}
