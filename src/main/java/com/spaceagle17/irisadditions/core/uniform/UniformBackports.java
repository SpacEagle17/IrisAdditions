package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.backport.Backports;
import com.spaceagle17.irisadditions.core.log.Log;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

// Uniforms of newer Iris versions. H is the UniformHolder of Iris, which core/ must not know
public final class UniformBackports<H> {
    private final Map<String, BiConsumer<H, String>> byName = new LinkedHashMap<>();
    private final Set<String> logged = new HashSet<>();
    private final Backports declared;

    public UniformBackports() {
        this(BackportedUniforms.INSTANCE);
    }

    // For tests, the real setting and list depend on the Minecraft version
    UniformBackports(Backports declared) {
        this.declared = declared;
    }

    private static void debugLog(String message) {
        Log.debug("[UniformBackports] " + message);
    }

    // The adder gets the name, so that it always matches the define
    public void add(String name, BiConsumer<H, String> adder) {
        if (!declared.names().contains(name)) {
            throw new IllegalStateException("Uniform missing in BackportedUniforms: " + name);
        }
        if (byName.putIfAbsent(name, adder) != null) {
            throw new IllegalStateException("Duplicate uniform: " + name);
        }
    }

    public void addTo(H holder) {
        byName.forEach((name, adder) -> {
            if (!declared.isNeeded(name)) return;
            adder.accept(holder, name);
            if (logged.add(name)) debugLog("Added uniform " + name);
        });
    }
}
