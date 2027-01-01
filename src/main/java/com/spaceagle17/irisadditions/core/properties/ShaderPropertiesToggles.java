package com.spaceagle17.irisadditions.core.properties;

import com.spaceagle17.irisadditions.core.log.Log;

import java.util.function.Consumer;

// shaders.properties entries of newer Iris versions
// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/b3d90097e2d78dfd0bd9c2094063bbf3881085c7
// https://github.com/IrisShaders/Iris/commit/6a7223b03cac0f9c3d65d9f0650cb02df99bf505
// https://github.com/IrisShaders/Iris/pull/3475
public final class ShaderPropertiesToggles {
    public static final ShaderPropertiesToggles ALL = new ShaderPropertiesToggles();

    public boolean sky = true;
    public boolean stars = true;
    public boolean weather = true;
    public boolean weatherParticles = true;
    public boolean beaconBeamShadow = false;

    public void read(String key, String value) {
        readBoolean(key, value, "beacon.beam.shadow", bool -> beaconBeamShadow = bool);

        //? if <1.20.5 {
        /*readBoolean(key, value, "stars", bool -> stars = bool);
        readBoolean(key, value, "sky", bool -> sky = bool);

        if ("weather".equals(key)) {
            String[] parts = value.split(" ");

            weather = parts[0].equals("true");

            if (parts.length > 1) {
                weatherParticles = parts[1].equals("true");
            }
        }
        *///?}
    }

    private static void readBoolean(String key, String value, String expectedKey, Consumer<Boolean> handler) {
        if (!expectedKey.equals(key)) return;

        if ("true".equals(value) || "1".equals(value)) {
            handler.accept(true);
        } else if ("false".equals(value) || "0".equals(value)) {
            handler.accept(false);
        } else {
            Log.warn("Unexpected value for boolean key " + key + " in shaders.properties: got " + value
                    + ", but expected either true or false");
        }
    }

    public interface Holder {
        ShaderPropertiesToggles irisAdditions$getToggles();
    }
}
