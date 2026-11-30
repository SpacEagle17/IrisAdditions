package com.spaceagle17.irisadditions.mixin.fixes.folderPackCheckFix;

//? if <=1.21.10 {
/*import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.Iris;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.file.Path;

// Adapted from Iris by Luna (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/2857
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = Iris.class, remap = false)
public abstract class IrisMixin {
    @Inject(
            method = "isValidShaderpack",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/nio/file/Files;walk(Ljava/nio/file/Path;[Ljava/nio/file/FileVisitOption;)Ljava/util/stream/Stream;",
                    ordinal = 0
            ),
            cancellable = true
    )
    private static void irisAdditions$onlyCheckShadersFolder(Path pack, CallbackInfoReturnable<Boolean> cir) {
        if (Fixes.FOLDER_PACK_CHECK.isEnabled()) {
            cir.setReturnValue(pack.resolve("shaders").toFile().exists());
        }
    }
}
*///?}
