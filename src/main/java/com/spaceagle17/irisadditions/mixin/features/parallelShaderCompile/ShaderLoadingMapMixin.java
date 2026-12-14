package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if >=1.21.2 <26.3 {
/*import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.gpu.GpuVendor;
import com.spaceagle17.irisadditions.iris.ParallelShaderCompile;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.gl.IrisRenderSystem;
import net.irisshaders.iris.gl.shader.ShaderCompileException;
import net.irisshaders.iris.pipeline.programs.ShaderLoadingMap;
import org.lwjgl.opengl.GL20C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// This was messy :D
// The constructor creates every shader of the pipeline, ShaderCreatorMixin only hands their compiles to the driver meanwhile
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderLoadingMap.class, remap = false)
public abstract class ShaderLoadingMapMixin {
    @Inject(method = "<init>", at = @At(value = "INVOKE",
            target = "Lnet/irisshaders/iris/pipeline/programs/ShaderKey;values()[Lnet/irisshaders/iris/pipeline/programs/ShaderKey;"))
    private void irisAdditions$startDeferring(CallbackInfo ci) {
        // Only AMD gains, my GTX 1660 was slower with it
        ParallelShaderCompile.deferring = Features.PARALLEL_SHADER_COMPILE.isEnabled() && GpuVendor.current() == GpuVendor.AMD;
    }

    // Every compile is handed over, so now link and ask for the results
    @Inject(method = "<init>", at = @At("TAIL"))
    private void irisAdditions$linkAndCheck(CallbackInfo ci) {
        if (!ParallelShaderCompile.deferring) return;
        ParallelShaderCompile.deferring = false;

        ((ShaderLoadingMap) (Object) this).forAllShaders((key, shader) -> {
            if (shader == null) return;

            //? if >=1.21.5 {
            int program = shader.id().program();
            //?} else {
            /^int program = shader.id();
            ^///?}
            GL20C.glLinkProgram(program);

            int[] count = new int[1];
            int[] shaders = new int[5];
            GL20C.glGetAttachedShaders(program, count, shaders);
            for (int i = 0; i < count[0]; i++) {
                String log = IrisRenderSystem.getShaderInfoLog(shaders[i]);
                if (!log.isEmpty()) Iris.logger.warn("Shader compilation log for " + key.getName() + ": " + log);
                if (GL20C.glGetShaderi(shaders[i], GL20C.GL_COMPILE_STATUS) != GL20C.GL_TRUE) {
                    throw new ShaderCompileException(key.getName(), log);
                }
                //? if <1.21.5 {
                /^IrisRenderSystem.detachShader(program, shaders[i]);
                GL20C.glDeleteShader(shaders[i]);
                ^///?}
            }
        });
    }
}
*///?}
