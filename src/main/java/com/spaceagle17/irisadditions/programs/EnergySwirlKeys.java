package com.spaceagle17.irisadditions.programs;

import com.spaceagle17.irisadditions.core.program.BackportedPrograms;
import net.irisshaders.iris.pipeline.programs.ShaderKey;

// The keys which ShaderKeyMixin adds for energy swirls
public final class EnergySwirlKeys {
    private EnergySwirlKeys() {}

    public static ShaderKey replace(ShaderKey key) {
        if (key == ShaderKey.ENTITIES_CUTOUT && BackportedPrograms.INSTANCE.isNeeded("gbuffers_energy_swirl")) {
            return ShaderKey.valueOf("ENERGY_SWIRL");
        }
        if (key == ShaderKey.SHADOW_ENTITIES_CUTOUT && BackportedPrograms.INSTANCE.isNeeded("shadow_energy_swirl")) {
            return ShaderKey.valueOf("SHADOW_ENERGY_SWIRL");
        }
        return key;
    }
}
