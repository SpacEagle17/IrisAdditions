package com.spaceagle17.irisadditions.mixin.features.skyAndWeatherProperties;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.spaceagle17.irisadditions.core.properties.ShaderPropertiesToggles;
import net.irisshaders.iris.Iris;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/b3d90097e2d78dfd0bd9c2094063bbf3881085c7
// https://github.com/IrisShaders/Iris/commit/6a7223b03cac0f9c3d65d9f0650cb02df99bf505
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
    @WrapWithCondition(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSnowAndRain(Lnet/minecraft/client/renderer/LightTexture;FDDD)V"))
    private boolean irisAdditions$disableWeather(LevelRenderer instance, LightTexture lightTexture, float f, double d, double e, double g) {
        return irisAdditions$toggles().weather;
    }

    @ModifyExpressionValue(method = "tickRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 1))
    private Object irisAdditions$disableRainParticles(Object original) {
        return irisAdditions$toggles().weatherParticles ? original : ParticleStatus.MINIMAL;
    }

    @WrapWithCondition(method = "renderSky",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;drawWithShader(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V"),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FogRenderer;levelFogColor()V"),
                    to = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;unbind()V", ordinal = 0)),
            allow = 1)
    private boolean irisAdditions$beforeDrawSkyDisc(VertexBuffer instance, Matrix4f modelViewMatrix, Matrix4f projectionMatrix, ShaderInstance shader) {
        return irisAdditions$toggles().sky;
    }

    @ModifyExpressionValue(method = "renderSky", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects;getSunriseColor(FF)[F"))
    private float[] irisAdditions$beforeDrawHorizon(float[] original) {
        return irisAdditions$toggles().sky ? original : null;
    }

    @ModifyExpressionValue(method = "renderSky", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel$ClientLevelData;getHorizonHeight(Lnet/minecraft/world/level/LevelHeightAccessor;)D"))
    private double irisAdditions$beforeDrawHorizon(double original) {
        return irisAdditions$toggles().sky ? original : Double.NEGATIVE_INFINITY;
    }

    @ModifyExpressionValue(method = "renderSky", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getStarBrightness(F)F"))
    private float irisAdditions$beforeDrawStars(float original) {
        return irisAdditions$toggles().stars ? original : -0.1f;
    }

    @Unique
    private static ShaderPropertiesToggles irisAdditions$toggles() {
        return Iris.getPipelineManager().getPipelineNullable() instanceof ShaderPropertiesToggles.Holder holder
                ? holder.irisAdditions$getToggles() : ShaderPropertiesToggles.ALL;
    }
}
*///?}
