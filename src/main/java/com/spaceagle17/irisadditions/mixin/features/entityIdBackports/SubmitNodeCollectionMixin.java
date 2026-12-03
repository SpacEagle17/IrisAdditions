package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

//? if >=26.3 {
import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import net.irisshaders.iris.mixinterface.ModelStorage;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.feature.TextFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(SubmitNodeCollection.class)
public abstract class SubmitNodeCollectionMixin {
    // Name tags are text since 26.3
    @Inject(method = "nameTag", at = @At("RETURN"))
    private static void irisAdditions$nameTagId(CallbackInfoReturnable<TextFeatureRenderer.Submit> cir) {
        if (!ShaderEntityIds.NAME_TAG.begin()) return;
        ((ModelStorage) (Object) cir.getReturnValue()).iris$capture();
        ShaderEntityIds.NAME_TAG.end();
    }
}
//?}
