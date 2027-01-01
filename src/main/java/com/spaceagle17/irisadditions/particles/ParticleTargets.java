package com.spaceagle17.irisadditions.particles;

public final class ParticleTargets {
    public static final String VERTEX_FORMAT = "Lcom/mojang/blaze3d/vertex/VertexFormat;";
    public static final String TOPOLOGY = "Lcom/mojang/renderpearl/api/pipeline/PrimitiveTopology;";

    // The star also selects the overloads NeoForge adds
    //? if >=26.3 {
    public static final String WEATHER_METHOD = "prepare*";
    public static final String WEATHER_INSTANCES = "prepareInstances(Lcom/mojang/blaze3d/vertex/VertexConsumer;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;FIF)V";
    //?} else if >=1.21.4 {
    /*public static final String WEATHER_METHOD = "render*";
    public static final String WEATHER_INSTANCES = "renderInstances(Lcom/mojang/blaze3d/vertex/VertexConsumer;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;FIF)V";
    *///?} else {
    /*public static final String WEATHER_METHOD = "render*";
    public static final String WEATHER_INSTANCES = "renderInstances(Lcom/mojang/blaze3d/vertex/Tesselator;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;FIF)V";
    *///?}

    //? if >=1.21.4 {
    public static final String PARTICLE_RENDER = "renderParticleType*";
    //?} else if forge {
    /*// Production Forge names the added overload without SRG, so the star misses it
    public static final String PARTICLE_RENDER = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/LightTexture;Lnet/minecraft/client/Camera;FLnet/minecraft/client/renderer/culling/Frustum;)V";
    *///?} else {
    /*public static final String PARTICLE_RENDER = "render*";
    *///?}

    //? if >=26.1 {
    public static final String QUAD_STATE = "net/minecraft/client/renderer/state/level/QuadParticleRenderState";
    public static final String QUAD_STATE_CLASS = "net.minecraft.client.renderer.state.level.QuadParticleRenderState";
    //?} else {
    /*public static final String QUAD_STATE = "net/minecraft/client/renderer/state/QuadParticleRenderState";
    public static final String QUAD_STATE_CLASS = "net.minecraft.client.renderer.state.QuadParticleRenderState";
    *///?}

    //? if >=1.21.11 {
    public static final String RENDER_TYPE_CLASS = "net.minecraft.client.renderer.rendertype.RenderType";
    //?} else {
    /*public static final String RENDER_TYPE_CLASS = "net.minecraft.client.renderer.RenderType$CompositeRenderType";
    *///?}

    private ParticleTargets() {}
}
