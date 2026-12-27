package com.spaceagle17.irisadditions.iris;

//? if <1.21.2 {
/*import com.mojang.blaze3d.vertex.VertexFormat;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.gpu.GpuVendor;
import net.irisshaders.iris.gl.shader.ShaderWorkarounds;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.transform.PatchShaderType;
import net.minecraft.client.renderer.ShaderInstance;
import org.lwjgl.opengl.GL20C;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
*///?}

//? if <26.3 {
/*public final class ParallelShaderCompile {
    //? if <1.21.2 {
    /^// Gives every program to the driver before Iris builds them one by one, so it compiles them side by side and Iris then gets them from its cache
    // Adapted from the PipelineWarmer of Emberlens by shuttheirprayer (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt, https://github.com/shuttheirprayer/Emberlens

    // Iris binds these with a prefix, and the driver only finds a program again if it is linked the same way
    private static final Set<String> IRIS_ATTRIBUTES = Set.of("Position", "Color", "Normal", "UV0", "UV1", "UV2");
    private static boolean warming;

    public static boolean isWarming() {
        return warming;
    }

    // Runs the shader factory of the pipeline once, in which the shaders are only submitted and not created
    public static void warm(Function<ShaderKey, ShaderInstance> factory, Set<ShaderInstance> loadedShaders) {
        // Only works on AMD, on Nvidia it actually slows down compilation smh
        if (!Features.PARALLEL_SHADER_COMPILE.isEnabled() || GpuVendor.current() != GpuVendor.AMD) return;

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

    // Same order as ShaderInstance.attachToProgram and ExtendedShader.attachExtraShaders, Mesa includes the attach order in its program cache key
    private static final PatchShaderType[] ATTACH_ORDER = {
        PatchShaderType.FRAGMENT, PatchShaderType.VERTEX, PatchShaderType.GEOMETRY,
        PatchShaderType.TESS_CONTROL, PatchShaderType.TESS_EVAL
    };

    public static void submit(Map<PatchShaderType, String> sources, VertexFormat format) {
        int program = GL20C.glCreateProgram();
        for (PatchShaderType type : ATTACH_ORDER) {
            String source = sources.get(type);
            if (source == null) continue;
            int shader = GL20C.glCreateShader(type.glShaderType.id);
            ShaderWorkarounds.safeShaderSource(shader, source);
            GL20C.glCompileShader(shader);
            GL20C.glAttachShader(program, shader);
            GL20C.glDeleteShader(shader);
        }

        List<String> attributes = format.getElementAttributeNames();
        for (int i = 0; i < attributes.size(); i++) {
            String name = attributes.get(i);
            GL20C.glBindAttribLocation(program, i, IRIS_ATTRIBUTES.contains(name) ? "iris_" + name : name);
        }
        GL20C.glLinkProgram(program);
        GL20C.glDeleteProgram(program);
    }
    ^///?} else {
    // True while Iris builds its shaders and their compile checks and links are put off, only set on the render thread
    public static boolean deferring;
    //?}

    private ParallelShaderCompile() {}
}
*///?}
