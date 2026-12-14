package com.spaceagle17.irisadditions.mixin.features.parallelShaderCompile;

//? if <1.20.5 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.spaceagle17.irisadditions.core.feature.Features;
import net.irisshaders.iris.helpers.Tri;
import org.spongepowered.asm.mixin.Mixin;

import java.util.Objects;

// Iris compares the parts by identity, so the texture names of a reloaded pack never match the cached ones.
// https://github.com/IrisShaders/Iris/commit/b4e0e105627c01ec32f8bf607630f9e92c20addf
@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = Tri.class, remap = false)
public abstract class TriMixin {
    @WrapMethod(method = "equals")
    private boolean irisAdditions$compareValues(Object obj, Operation<Boolean> original) {
        if (!Features.PARALLEL_SHADER_COMPILE.isEnabled() || !(obj instanceof Tri<?, ?, ?> other)) return original.call(obj);
        Tri<?, ?, ?> self = (Tri<?, ?, ?>) (Object) this;
        return Objects.equals(self.first(), other.first()) && Objects.equals(self.second(), other.second()) && Objects.equals(self.third(), other.third());
    }
}
*///?}
