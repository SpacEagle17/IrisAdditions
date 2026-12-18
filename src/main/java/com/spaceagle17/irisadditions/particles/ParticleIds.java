package com.spaceagle17.irisadditions.particles;

import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;
import it.unimi.dsi.fastutil.objects.Object2IntFunction;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.minecraft.world.level.block.state.BlockState;

// Adapted from Iris by SpacEagle17 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3487
public final class ParticleIds {
    private static final NamespacedId BLOCK = new NamespacedId("minecraft", "block");
    private static final NamespacedId RAIN = new NamespacedId("minecraft", "weather_rain");
    private static final NamespacedId SNOW = new NamespacedId("minecraft", "weather_snow");

    // Null while the feature is off
    private static Object2IntFunction<NamespacedId> ids;
    private static int current;

    private ParticleIds() {}

    public static void load(Object2IntFunction<NamespacedId> map) {
        ids = Features.PARTICLE_PROPERTIES.isEnabled() ? map : null;
        // Sodium 0.5 for 1.20.1 has no way to register a serializer
        //? if >=1.21.1 {
        if (ids != null && sodiumPresent()) {
            ParticleSodium.register();
        }
        //?}
        Log.debug("[ParticleIds] " + (ids == null ? "off" : "loaded"));
    }

    //? if >=1.21.1 {
    private static boolean sodiumPresent() {
        try {
            Class.forName("net.caffeinemc.mods.sodium.api.vertex.serializer.VertexSerializerRegistry");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
    //?}

    public static boolean isActive() {
        return ids != null;
    }

    public static int getCurrent() {
        return current;
    }

    public static void setCurrent(int particle) {
        current = particle;
    }

    /**
     * Packs the particle and block IDs into the two unsigned shorts of the particle vertex format. Both are stored
     * plus one so that a missing ID (-1) is zero.
     */
    private static int pack(int particleId, int blockId) {
        return ((particleId + 1) & 0xFFFF) | (((blockId + 1) & 0xFFFF) << 16);
    }

    public static int packed(NamespacedId type, BlockState block) {
        if (ids == null) {
            return 0;
        }
        var blockIds = WorldRenderingSettings.INSTANCE.getBlockStateIds();
        return pack(ids.applyAsInt(type), block == null || blockIds == null ? -1 : blockIds.getOrDefault(block, -1));
    }

    public static int packedBlockParticle(BlockState block) {
        return packed(BLOCK, block);
    }

    public static void setRain() {
        current = packed(RAIN, null);
    }

    public static void setSnow() {
        current = packed(SNOW, null);
    }
}
