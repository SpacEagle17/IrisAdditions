package com.spaceagle17.irisadditions.distanthorizons;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.compat.dh.DHCompat;
import net.irisshaders.iris.compat.dh.DHCompatInternal;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
*///?}

public final class DHUtils {
    public static final String DECODE_NORMAL = """
            vec3 iris_decodeDhNormal(uvec2 packedNormal) {
                vec2 oct = vec2(packedNormal) * (2.0 / 255.0) - 1.0;
                vec3 normal = vec3(oct, 1.0 - abs(oct.x) - abs(oct.y));
                if (normal.z < 0.0) {
                    normal.xy = (1.0 - abs(oct.yx)) * (2.0 * step(vec2(0.0), oct) - 1.0);
                }
                return normalize(normal);
            }""";

    private DHUtils() {}

    //? if <=26.2 {
    /*// The solid Distant Horizons program of Iris, null if Iris does not replace the one of Distant Horizons.
    // Also asked by the LOD building threads, so this only reads
    public static Object solidProgram() {
        DHCompatInternal internal = compat();
        return internal == null ? null : internal.getSolidShader();
    }

    public static DHCompatInternal compat() {
        WorldRenderingPipeline pipeline = Iris.getPipelineManager().getPipelineNullable();
        if (pipeline == null) return null;
        DHCompat compat = pipeline.getDHCompat();
        return compat != null && compat.getInstance() instanceof DHCompatInternal internal && internal.shouldOverride ? internal : null;
    }

    public static boolean allowsModels(Object solidProgramReadingNewFormat) {
        return solidProgramReadingNewFormat == null || shaderDrawsModels(solidProgramReadingNewFormat);
    }

    public static boolean shaderDrawsModels(Object solidProgram) {
        return Features.DISTANT_HORIZONS_MODELS.isEnabled()
                && solidProgram instanceof DHModelProgram program && program.irisAdditions$drawsModels();
    }
    *///?}
}
