package com.spaceagle17.irisadditions.mixin.fixes.customUniformLogFix;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import com.spaceagle17.irisadditions.core.log.Log;
import net.irisshaders.iris.IrisLogging;
import net.irisshaders.iris.uniforms.custom.CustomUniforms;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = CustomUniforms.class, remap = false)
public abstract class CustomUniformsMixin {
    @WrapOperation(
            method = "<init>",
            at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/IrisLogging;warn(Ljava/lang/String;Ljava/lang/Throwable;)V")
    )
    private void irisAdditions$shortResolveError(IrisLogging logger, String message, Throwable cause,
                                                 Operation<Void> original) {
        if (!Fixes.CUSTOM_UNIFORM_LOG.isEnabled()) {
            original.call(logger, message, cause);
            return;
        }
        // Iris appends the whole expression tree after the reason
        int expression = message.indexOf(" ( = ");
        Log.irisLogger.warn(expression == -1 ? message : message.substring(0, expression));
        Log.irisLogger.debug(message, cause);
    }
}
