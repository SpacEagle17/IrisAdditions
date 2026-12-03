package com.spaceagle17.irisadditions.mixin.features.entityIdBackports;

//? if >=1.21.9 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.spaceagle17.irisadditions.entityids.ShaderEntityIds;
import net.minecraft.client.renderer.feature.ShadowFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
//? if >=26.2 {
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import java.util.List;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollection;
*///?}

// The whole method is wrapped, as Sodium cancels it at its start and writes the shadow vertices itself
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(ShadowFeatureRenderer.class)
public abstract class ShadowFeatureRendererMixin {
    //? if >=26.2 {
    @WrapMethod(method = "buildGroup")
    private void irisAdditions$setShadowId(FeatureFrameContext context, List<ShadowFeatureRenderer.Submit> submits, Operation<Void> original) {
        ShaderEntityIds.ENTITY_SHADOW.begin();
        original.call(context, submits);
        ShaderEntityIds.ENTITY_SHADOW.end();
    }
    //?} else {
    /*//? if >=26.1 {
    /^@WrapMethod(method = "renderTranslucent")
    ^///?} else {
    @WrapMethod(method = "render")
    //?}
    private void irisAdditions$setShadowId(SubmitNodeCollection nodes, MultiBufferSource.BufferSource buffers, Operation<Void> original) {
        ShaderEntityIds.ENTITY_SHADOW.begin();
        original.call(nodes, buffers);
        ShaderEntityIds.ENTITY_SHADOW.end();
    }
    *///?}
}
//?}
