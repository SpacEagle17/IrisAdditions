package com.spaceagle17.irisadditions.particles;

//? if >=1.21.1 {
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.caffeinemc.mods.sodium.api.memory.MemoryIntrinsics;
import net.caffeinemc.mods.sodium.api.vertex.serializer.VertexSerializer;
import net.caffeinemc.mods.sodium.api.vertex.serializer.VertexSerializerRegistry;
import org.lwjgl.system.MemoryUtil;

// Kept apart so nothing loads Sodium without it
// Adapted from Iris by SpacEagle17 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3487
final class ParticleSodium implements VertexSerializer {
    private static final int SRC_STRIDE = DefaultVertexFormat.PARTICLE.getVertexSize();
    private static final int DST_STRIDE = ParticleFormat.PARTICLE.getVertexSize();

    private static boolean registered;

    static void register() {
        if (registered) {
            return;
        }
        registered = true;
        VertexSerializerRegistry.instance().registerSerializer(DefaultVertexFormat.PARTICLE, ParticleFormat.PARTICLE, new ParticleSodium());
    }

    @Override
    public void serialize(long src, long dst, int vertexCount) {
        int particle = ParticleIds.getCurrent();

        for (int i = 0; i < vertexCount; i++) {
            MemoryIntrinsics.copyMemory(src, dst, SRC_STRIDE);
            MemoryUtil.memPutInt(dst + ParticleFormat.OFFSET, particle);

            src += SRC_STRIDE;
            dst += DST_STRIDE;
        }
    }
}
//?}
