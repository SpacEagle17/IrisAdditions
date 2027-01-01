package com.spaceagle17.irisadditions.particles;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
//? if >=26.2 {
import com.mojang.renderpearl.api.GpuFormat;
//?}
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
//? if <1.21.1 {
/*import com.google.common.collect.ImmutableMap;
*///?}
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.vertices.ImmediateState;

// Adapted from Iris by SpacEagle17 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3487
public final class ParticleFormat {
    // Not mc_Entity, so Iris never rewrites it as a signed attribute
    public static final String ATTRIBUTE = "iris_ParticleEntity";
    public static final VertexFormat PARTICLE;
    public static final int OFFSET;
    //? if <26.2 {
    /*public static final VertexFormatElement ELEMENT;
    *///?}
    // Above 0 while Minecraft renders its own particles or weather, so the buffers of other mods stay vanilla
    private static int vanillaRender;

    static {
        //? if >=26.2 {
        var builder = VertexFormat.builder(0);
        for (VertexFormatElement element : DefaultVertexFormat.PARTICLE.getElements()) {
            builder.addAttribute(element.name(), element.format());
        }
        PARTICLE = builder.addAttribute(ATTRIBUTE, GpuFormat.RG16_UINT).build();
        OFFSET = PARTICLE.getElement(ATTRIBUTE).offset();
        //?} else if >=1.21.1 {
        /*ELEMENT = register();
        var builder = VertexFormat.builder();
        var elements = DefaultVertexFormat.PARTICLE.getElements();
        var names = DefaultVertexFormat.PARTICLE.getElementAttributeNames();
        for (int i = 0; i < elements.size(); i++) {
            builder.add(names.get(i), elements.get(i));
        }
        PARTICLE = builder.add(ATTRIBUTE, ELEMENT).build();
        OFFSET = PARTICLE.getOffset(ELEMENT);
        *///?} else {
        /*// The UV usage makes it bind as an integer attribute
        ELEMENT = new VertexFormatElement(15, VertexFormatElement.Type.USHORT, VertexFormatElement.Usage.UV, 2);
        var elements = DefaultVertexFormat.PARTICLE.getElements();
        var names = DefaultVertexFormat.PARTICLE.getElementAttributeNames();
        var builder = ImmutableMap.<String, VertexFormatElement>builder();
        for (int i = 0; i < elements.size(); i++) {
            builder.put(names.get(i), elements.get(i));
        }
        PARTICLE = new VertexFormat(builder.put(ATTRIBUTE, ELEMENT).build());
        OFFSET = PARTICLE.getVertexSize() - ELEMENT.getByteSize();
        *///?}
    }

    private ParticleFormat() {}

    public static boolean isVanillaRender() {
        return vanillaRender > 0;
    }

    public static void enterVanillaRender() {
        vanillaRender++;
    }

    public static void exitVanillaRender() {
        vanillaRender--;
    }

    // A mesh which is already built has to be drawn in the format it was built with
    public static void drawAsBuilt(VertexFormat format, Runnable draw) {
        int old = vanillaRender;
        vanillaRender = isParticle(format) ? 1 : 0;
        try {
            draw.run();
        } finally {
            vanillaRender = old;
        }
    }

    //? if >=26.1 <26.2 {
    /*// Taken from the top so it never meets the IDs other mods take from the bottom
    private static VertexFormatElement register() {
        int id = VertexFormatElement.MAX_COUNT - 1;
        while (VertexFormatElement.byId(id) != null) {
            id--;
        }
        return VertexFormatElement.register(id, 0, VertexFormatElement.Type.USHORT, false, 2);
    }
    *///?} else if >=1.21.1 <26.1 {
    /*private static VertexFormatElement register() {
        int lastUv = 0;
        for (int i = 0; i < VertexFormatElement.MAX_COUNT; i++) {
            if (VertexFormatElement.byId(i) != null) {
                lastUv = Math.max(lastUv, VertexFormatElement.byId(i).index());
            }
        }
        int id = VertexFormatElement.MAX_COUNT - 1;
        while (VertexFormatElement.byId(id) != null) {
            id--;
        }
        // The UV usage makes it bind as an integer attribute
        return VertexFormatElement.register(id, lastUv + 1, VertexFormatElement.Type.USHORT, VertexFormatElement.Usage.UV, 2);
    }
    *///?}

    public static boolean isParticle(VertexFormat format) {
        //? if >=26.2 {
        return format.contains(ATTRIBUTE);
        //?} else if >=1.21.1 {
        /*return format.contains(ELEMENT);
        *///?} else {
        /*return format.getElementAttributeNames().contains(ATTRIBUTE);
        *///?}
    }

    public static boolean shouldExtend() {
        //? if >=1.21.1 {
        return ParticleIds.isActive() && Iris.isPackInUseQuick() && ImmediateState.isRenderingLevel && !ImmediateState.skipExtension.get();
        //?} else {
        /*return ParticleIds.isActive() && Iris.isPackInUseQuick() && ImmediateState.isRenderingLevel;
        *///?}
    }
}
