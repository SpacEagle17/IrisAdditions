package com.spaceagle17.irisadditions.realtime;

//? if <=26.2 {
/*import com.spaceagle17.irisadditions.mixin.features.realtimeSettings.IrisAccessor;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.shaderpack.option.ShaderPackOptions;
import net.irisshaders.iris.shaderpack.option.values.MutableOptionValues;

import java.util.Properties;
import java.util.function.Supplier;

public final class RealtimePacks {
    // Newer Iris passes these along as parameters, which a mixin cannot add
    public static final ThreadLocal<PackFiles> LOADING = new ThreadLocal<>();
    public static final ThreadLocal<RealtimeSettings> ACTIVE = ThreadLocal.withInitial(() -> RealtimeSettings.NONE);

    private RealtimePacks() {}

    public record PackFiles(Properties realtimeProperties, String shadersProperties) {}

    public static <V, T> T during(ThreadLocal<V> holder, V value, Supplier<T> action) {
        holder.set(value);
        try {
            return action.get();
        } finally {
            holder.remove();
        }
    }

    public static RealtimeSettings of(ShaderPackOptions options) {
        return ((RealtimeHolder) options).irisAdditions$getRealtimeSettings();
    }

    public static RealtimeSettings current() {
        return Iris.getCurrentPack().map(pack -> of(pack.getShaderPackOptions())).orElse(RealtimeSettings.NONE);
    }

    public static void save() {
        Iris.getCurrentPack().ifPresent(pack -> {
            MutableOptionValues values = pack.getShaderPackOptions().getOptionValues().mutableCopy();

            // Store changed values from those currently in use by the shader pack
            Properties properties = new Properties();
            values.getBooleanValues().forEach((name, value) -> properties.setProperty(name, Boolean.toString(value)));
            values.getStringValues().forEach(properties::setProperty);

            IrisAccessor.irisAdditions$updateConfigFile(
                    Iris.getShaderpacksDirectory().resolve(Iris.getCurrentPackName() + ".txt"), properties);
        });
    }
}
*///?}
