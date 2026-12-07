package com.spaceagle17.irisadditions.mixin.features.realtimeSettings;

//? if <=26.2 {
/*import net.irisshaders.iris.Iris;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.nio.file.Path;
import java.util.Properties;

@SuppressWarnings({"unused", "UnusedMixin"})
@Mixin(value = Iris.class, remap = false)
public interface IrisAccessor {
    @Invoker("tryUpdateConfigPropertiesFile")
    static void irisAdditions$updateConfigFile(Path path, Properties properties) {
        throw new AssertionError();
    }
}
*///?}
