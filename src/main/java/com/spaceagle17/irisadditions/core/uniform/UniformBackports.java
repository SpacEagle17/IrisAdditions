package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.feature.Features;
import com.spaceagle17.irisadditions.core.log.Log;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

// Uniforms of newer Iris versions. H is the UniformHolder of Iris, which core/ must not know
public final class UniformBackports<H> {
    private final Map<String, Backport<H>> byName = new LinkedHashMap<>();
    private final Set<String> logged = new HashSet<>();
    private final Feature setting;
    private final Map<String, String> declared;

    public UniformBackports() {
        this(Features.UNIFORM_BACKPORTS, BackportedUniforms.all());
    }

    // For tests, the real setting and list depend on the Minecraft version
    UniformBackports(Feature setting, Map<String, String> declared) {
        this.setting = setting;
        this.declared = declared;
    }

    private static void debugLog(String message) {
        Log.debug("[UniformBackports] " + message);
    }

    // The adder gets the name, so that it always matches the define
    public void add(String name, BiConsumer<H, String> adder) {
        if (!declared.containsKey(name)) {
            throw new IllegalStateException("Uniform missing in BackportedUniforms: " + name);
        }
        register(name, new Backport<>(declared.get(name), adder));
    }

    public Set<String> names() {
        return byName.keySet();
    }

    private void register(String name, Backport<H> backport) {
        if (byName.putIfAbsent(name, backport) != null) {
            throw new IllegalStateException("Duplicate uniform: " + name);
        }
    }

    public void addTo(H holder) {
        for (String name : neededNames()) {
            byName.get(name).adder().accept(holder, name);
            if (logged.add(name)) debugLog("Added uniform " + name);
        }
    }

    public List<String> defines() {
        return neededNames().stream().map(UniformBackports::define).toList();
    }

    private List<String> neededNames() {
        if (!setting.isEnabled()) return List.of();
        return byName.keySet().stream().filter(name -> !byName.get(name).isInIris()).toList();
    }

    static String define(String name) {
        return "IRIS_ADDITIONS_UNIFORM_" + name.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toUpperCase(Locale.ROOT);
    }

    private record Backport<H>(String includedSinceIris, BiConsumer<H, String> adder) {
        boolean isInIris() {
            return BackportedUniforms.isInIris(includedSinceIris);
        }
    }
}
