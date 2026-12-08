package com.spaceagle17.irisadditions.mixin.fixes.atMidBlockLightLevelFix;

//? if <26.2 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.spaceagle17.irisadditions.core.feature.Fixes;
import net.irisshaders.iris.vertices.IrisVertexFormats;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;
//? if <1.20.5 {
/^import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
^///?}

// Adapted from Iris by fayer3 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3329
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = IrisVertexFormats.class, remap = false)
public abstract class IrisVertexFormatsMixin {
    // at_midBlock gets 4 bytes instead of 3, so its w component is read from the vertex
    @ModifyExpressionValue(
            method = "<clinit>",
            at = @At(value = "CONSTANT", args = "intValue=3"),
            slice = @Slice(
                    from = @At(value = "FIELD", target = "Lnet/irisshaders/iris/vertices/IrisVertexFormats;TANGENT_ELEMENT", opcode = Opcodes.PUTSTATIC),
                    to = @At(value = "FIELD", target = "Lnet/irisshaders/iris/vertices/IrisVertexFormats;MID_BLOCK_ELEMENT", opcode = Opcodes.PUTSTATIC)
            )
    )
    private static int irisAdditions$midBlockSize(int size) {
        return Fixes.AT_MID_BLOCK_LIGHT_LEVEL.isEnabled() ? 4 : size;
    }

    // The fourth byte was padding before, which has to go to keep the vertex size
    //? if >=1.20.5 {
    @ModifyExpressionValue(
            method = "<clinit>",
            at = @At(value = "CONSTANT", args = "intValue=1", ordinal = 0),
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "stringValue=at_midBlock"),
                    to = @At(value = "FIELD", target = "Lnet/irisshaders/iris/vertices/IrisVertexFormats;TERRAIN", opcode = Opcodes.PUTSTATIC)
            )
    )
    private static int irisAdditions$removePadding(int bytes) {
        return Fixes.AT_MID_BLOCK_LIGHT_LEVEL.isEnabled() ? 0 : bytes;
    }
    //?} else {
    /^@WrapOperation(
            method = "<clinit>",
            at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableMap$Builder;put(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableMap$Builder;", ordinal = 0),
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=Padding2"))
    )
    private static ImmutableMap.Builder<Object, Object> irisAdditions$removePadding(ImmutableMap.Builder<Object, Object> elements, Object name, Object element, Operation<ImmutableMap.Builder<Object, Object>> original) {
        return Fixes.AT_MID_BLOCK_LIGHT_LEVEL.isEnabled() ? elements : original.call(elements, name, element);
    }
    ^///?}
}
*///?}
