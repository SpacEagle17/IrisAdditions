package com.spaceagle17.irisadditions.iris;

//? if <1.21.2 {
/*import com.mojang.blaze3d.platform.GlUtil;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.minecraft.client.renderer.ShaderInstance;
import org.lwjgl.opengl.GL20C;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

// Gives every program to the driver before Iris builds them one by one, so it compiles them side by side and Iris then gets them from its cache
// Adapted from the PipelineWarmer of Emberlens by shuttheirprayer (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt, https://github.com/shuttheirprayer/Emberlens
public final class ParallelShaderCompile {
    // Iris binds these with a prefix, and the driver only finds a program again if it is linked the same way
    private static final Set<String> IRIS_ATTRIBUTES = Set.of("Position", "Color", "Normal", "UV0", "UV1", "UV2");
    private static boolean warming;

    private ParallelShaderCompile() {}

    public static boolean isWarming() {
        return warming;
    }

    // Runs the shader factory of the pipeline once, in which the shaders are only submitted and not created
    public static void warm(Function<ShaderKey, ShaderInstance> factory, Set<ShaderInstance> loadedShaders) {
        // Only works on AMD, on Nvidia it actually slows down compilation smh
        String vendor = GlUtil.getVendor();
        if (!Features.PARALLEL_SHADER_COMPILE.isEnabled() || !(vendor.contains("AMD") || vendor.contains("ATI"))) return;

        warming = true;
        try {
            for (ShaderKey key : ShaderKey.values()) {
                factory.apply(key);
                loadedShaders.remove(null);
            }
        } finally {
            warming = false;
        }
    }

    public static void submit(Map<PatchShaderType, String> sources, VertexFormat format) {
        int program = GL20C.glCreateProgram();
        sources.forEach((type, source) -> {
            if (source == null) return;
            int shader = GL20C.glCreateShader(type.glShaderType.id);
            GL20C.glShaderSource(shader, source);
            GL20C.glCompileShader(shader);
            GL20C.glAttachShader(program, shader);
            GL20C.glDeleteShader(shader);
        });

        List<String> attributes = format.getElementAttributeNames();
        for (int i = 0; i < attributes.size(); i++) {
            String name = attributes.get(i);
            GL20C.glBindAttribLocation(program, i, IRIS_ATTRIBUTES.contains(name) ? "iris_" + name : name);
        }
        GL20C.glLinkProgram(program);
        GL20C.glDeleteProgram(program);
    }
}
*///?}
