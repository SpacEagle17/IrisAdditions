package com.spaceagle17.irisadditions.mixin.features.programBackports;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Features;
//? if <1.20.5 {
/*import com.spaceagle17.irisadditions.programs.ShadowVariants;
*///?}
import net.irisshaders.iris.gl.blending.AlphaTests;
import net.irisshaders.iris.gl.state.FogMode;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
//? if >=26.2 {
import net.irisshaders.iris.pipeline.transform.Patch;
//?}
import net.irisshaders.iris.shaderpack.loading.ProgramGroup;
import net.irisshaders.iris.shaderpack.loading.ProgramId;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/a595c7c4d666ed9793a3e8d257e17132ce0f24b6
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
// https://github.com/IrisShaders/Iris/pull/3475
@Mixin(value = ShaderKey.class, remap = false)
public abstract class ShaderKeyMixin {
    @Shadow
    public abstract ProgramId getProgram();

    @ModifyReturnValue(method = "$values", at = @At("RETURN"))
    private static ShaderKey[] irisAdditions$addKeys(ShaderKey[] original) {
        List<ShaderKey> keys = new ArrayList<>(Arrays.asList(original));
        //? if <1.20.5 {
        /*ProgramId shadowEntities = ProgramId.Shadow;
        *///?} else {
        ProgramId shadowEntities = ProgramId.ShadowEntities;
        //?}
        irisAdditions$add(keys, "ENERGY_SWIRL", ProgramId.Entities, FogMode.PER_VERTEX);
        irisAdditions$add(keys, "SHADOW_ENERGY_SWIRL", shadowEntities, FogMode.OFF);
        return keys.toArray(new ShaderKey[0]);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Unique
    private static void irisAdditions$add(List<ShaderKey> keys, String name, ProgramId program, FogMode fogMode) {
        if (keys.stream().anyMatch(key -> key.name().equals(name))) return;

        Constructor<?> constructor = ShaderKey.class.getDeclaredConstructors()[0];
        Object fullbright = Enum.valueOf((Class) constructor.getParameterTypes()[6], "FULLBRIGHT");
        keys.add(irisAdditions$create(constructor, name, keys.size(), program, AlphaTests.ONE_TENTH_ALPHA,
                IrisVertexFormats.ENTITY, fogMode, fullbright
                //? if >=26.2 {
                , Patch.VANILLA
                //?}
        ));
    }

    // Stands in for an invoker, which cannot be declared as LightingModel is not public in all versions :(((
    @Unique
    private static ShaderKey irisAdditions$create(Constructor<?> constructor, Object... arguments) {
        try {
            constructor.setAccessible(true);
            return (ShaderKey) MethodHandles.lookup().unreflectConstructor(constructor).invokeWithArguments(arguments);
        } catch (Throwable e) {
            throw new IllegalStateException("Could not add a shader key", e);
        }
    }

    @ModifyReturnValue(method = "getProgram", at = @At("RETURN"))
    private ProgramId irisAdditions$useBackportedProgram(ProgramId original) {
        if (!Features.PROGRAM_BACKPORTS.isEnabled()) return original;
        //? if <1.20.5 {
        /*if (ShadowVariants.buildingBlock) return ProgramId.valueOf("ShadowBlock");
        *///?}

        return switch (((ShaderKey) (Object) this).name()) {
            //? if <1.20.5 {
            /*case "SHADOW_TERRAIN_CUTOUT" -> ProgramId.ShadowCutout;
            case "SHADOW_ENTITIES_CUTOUT", "SHADOW_LIGHTNING", "SHADOW_TEXT", "SHADOW_TEXT_BG",
                 "SHADOW_TEXT_INTENSITY" -> ProgramId.valueOf("ShadowEntities");
            case "LIGHTNING" -> ProgramId.valueOf("Lightning");
            *///?}
            case "SHADOW_BEACON_BEAM" -> ProgramId.valueOf("ShadowBeaconBeam");
            case "ENERGY_SWIRL" -> ProgramId.valueOf("EnergySwirl");
            case "SHADOW_ENERGY_SWIRL" -> ProgramId.valueOf("ShadowEnergySwirl");
            default -> original;
        };
    }

    //? if <1.20.5 {
    /*@ModifyReturnValue(method = "getName", at = @At("RETURN"))
    private String irisAdditions$nameShadowBlock(String original) {
        return ShadowVariants.buildingBlock ? "shadow_block" : original;
    }
    *///?}

    @ModifyReturnValue(method = "isShadow", at = @At("RETURN"))
    private boolean irisAdditions$isShadow(boolean original) {
        return original || Features.PROGRAM_BACKPORTS.isEnabled() && getProgram().getGroup() == ProgramGroup.Shadow;
    }
}
