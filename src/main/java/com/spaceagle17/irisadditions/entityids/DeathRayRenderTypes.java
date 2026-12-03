package com.spaceagle17.irisadditions.entityids;

import net.irisshaders.iris.layer.GbufferPrograms;
//? if <1.21.9 {
/*import net.irisshaders.iris.layer.InnerWrappedRenderType;
*///?} else {
import net.irisshaders.iris.layer.OuterWrappedRenderType;
//?}
//? if >=1.21.11 {
import net.irisshaders.iris.layer.RenderingWrapper;
import net.minecraft.client.renderer.rendertype.RenderType;
//?} else {
/*import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
*///?}
//? if >=1.21.5 <1.21.9 {
/*import com.mojang.blaze3d.vertex.MeshData;
*///?}

// The death rays have no entity ID attribute, so it is set while they are drawn, like Iris does for lightning
public final class DeathRayRenderTypes {
    private static final String NAME = "iris_additions_dragon_death_rays";

    //? if >=1.21.11 {
    private static final RenderingWrapper SHARD = new RenderingWrapper() {
        @Override
        public void setup() {
            begin();
        }

        @Override
        public void clear() {
            end();
        }
    };
    //?} else {
    /*private static final RenderStateShard SHARD = new Shard();

    // An anonymous class does not compile on CI, where the parameter names of Minecraft repeat
    private static final class Shard extends RenderStateShard {
        private Shard() {
            super(NAME, DeathRayRenderTypes::begin, DeathRayRenderTypes::end);
        }
    }
    *///?}

    private DeathRayRenderTypes() {}

    private static void begin() {
        ShaderEntityIds.DRAGON_DEATH_RAYS.begin();
        GbufferPrograms.runFallbackEntityListener();
    }

    private static void end() {
        ShaderEntityIds.DRAGON_DEATH_RAYS.end();
        GbufferPrograms.runFallbackEntityListener();
    }

    // Iris removes outer wrappers while it renders entities, so older versions need an inner one
    public static RenderType wrap(RenderType type) {
        if (!ShaderEntityIds.DRAGON_DEATH_RAYS.isActive()) return type;
        //? if >=1.21.9 {
        return new OuterWrappedRenderType(NAME, type, SHARD);
        //?} else if >=1.21.5 {
        /*return new InnerWrappedRenderType(NAME, type, SHARD) {
            // The draw() of Iris does not apply the shard, so it is done here
            @Override
            public void draw(MeshData meshData) {
                SHARD.setupRenderState();
                super.draw(meshData);
                SHARD.clearRenderState();
            }
        };
        *///?} else {
        /*return new InnerWrappedRenderType(NAME, type, SHARD);
        *///?}
    }
}
