package com.spaceagle17.irisadditions.mixin.features.programBackports;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.programs.ShadowVariants;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.WorldRenderingPhase;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.programs.ShaderMap;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Function;

// Adapted from Iris by IMS (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/commit/db37a125d14cc53b666e33421e5885415e839770
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = ShaderMap.class, remap = false)
public abstract class ShaderMapMixin {
    @Unique
    private ShaderInstance irisAdditions$shadowBlock;

    // The entity shadow shader is built again with shadow_block, getShader uses that copy while block entities are drawn
    @Inject(method = "<init>", at = @At("TAIL"))
    private void irisAdditions$createShadowBlock(Function<ShaderKey, ShaderInstance> factory, CallbackInfo ci) {
        if (!Features.PROGRAM_BACKPORTS.isEnabled()) return;

        ShadowVariants.buildingBlock = true;
        try {
            irisAdditions$shadowBlock = factory.apply(ShaderKey.SHADOW_ENTITIES_CUTOUT);
        } finally {
            ShadowVariants.buildingBlock = false;
        }
    }

    @ModifyReturnValue(method = "getShader", at = @At("RETURN"))
    private ShaderInstance irisAdditions$useShadowBlock(ShaderInstance original, ShaderKey key) {
        if (irisAdditions$shadowBlock == null || key != ShaderKey.SHADOW_ENTITIES_CUTOUT) return original;

        WorldRenderingPipeline pipeline = Iris.getPipelineManager().getPipelineNullable();
        return pipeline != null && pipeline.getPhase() == WorldRenderingPhase.BLOCK_ENTITIES ? irisAdditions$shadowBlock : original;
    }
}
*///?}
