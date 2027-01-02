package com.spaceagle17.irisadditions.core.backport;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.Versions;
import com.spaceagle17.irisadditions.core.entityid.BackportedEntityIds;
import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.platform.Platform;
import com.spaceagle17.irisadditions.core.program.BackportedPrograms;
import com.spaceagle17.irisadditions.core.uniform.BackportedUniforms;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

// Things of newer versions which one setting adds, each with its own define and the mod versions which have it.
// Subclasses are kept apart from the code which uses Iris classes, so that the config can check them without Iris
public abstract class Backports {
    private final Map<String, Backport> byName = new LinkedHashMap<>();
    private final String definePrefix;
    private final String mixinPrefix;

    protected Backports(String definePrefix, String mixinPrefix) {
        this.definePrefix = definePrefix;
        this.mixinPrefix = mixinPrefix;
    }

    // Not a field, as the features ask these lists while they are built
    protected abstract Feature setting();

    // A method, as a field would initialize the subclasses along with this class
    private static List<Backports> all() {
        return List.of(BackportedUniforms.INSTANCE, BackportedEntityIds.INSTANCE, BackportedPrograms.INSTANCE);
    }

    public static List<String> allDefines() {
        return all().stream().flatMap(backports -> backports.defines().stream()).toList();
    }

    public static boolean allAllowMixin(String mixinName) {
        return all().stream().allMatch(backports -> backports.allowsMixin(mixinName));
    }

    protected final Backport add(String name) {
        Backport backport = new Backport();
        if (byName.putIfAbsent(name, backport) != null) {
            throw new IllegalStateException("Duplicate backport: " + name);
        }
        return backport;
    }

    public final Set<String> names() {
        return Collections.unmodifiableSet(byName.keySet());
    }

    public final boolean isIncluded(String name) {
        Backport backport = byName.get(name);
        return backport != null && backport.isIncluded();
    }

    // False for names which were not added on this version
    public final boolean isNeeded(String name) {
        Backport backport = byName.get(name);
        return backport != null && !backport.isIncluded() && setting().isEnabled();
    }

    public final List<String> defines() {
        return byName.keySet().stream().filter(this::isNeeded).map(this::define).toList();
    }

    private String define(String name) {
        return definePrefix + name.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toUpperCase(Locale.ROOT);
    }

    // Also true if there are none on this Minecraft version
    public final boolean allIncluded() {
        return byName.values().stream().allMatch(Backport::isIncluded);
    }

    // Mixins in <mixinPrefix><name> only serve that one, so they are skipped once an installed mod has it
    public boolean allowsMixin(String mixinName) {
        if (!mixinName.startsWith(mixinPrefix)) return true;

        String rest = mixinName.substring(mixinPrefix.length());
        int dot = rest.indexOf('.');
        return dot < 0 || !isIncluded(rest.substring(0, dot));
    }

    public static final class Backport {
        private final Map<String, String> includedSince = new HashMap<>();
        private volatile ModLookup modLookup;

        public Backport includedSince(String modId, String version) {
            if (Versions.toNumber(version).isEmpty()) {
                throw new IllegalArgumentException("Not a version: " + version);
            }
            includedSince.put(modId, version);
            return this;
        }

        // Cached, as this is asked while rendering and the installed mods do not change
        private boolean isIncluded() {
            Platform platform = Mods.platform();
            ModLookup lookup = modLookup;
            if (lookup == null || lookup.platform() != platform) {
                lookup = new ModLookup(platform, includedSince.entrySet().stream()
                        .anyMatch(entry -> Mods.isModAtLeast(entry.getKey(), entry.getValue())));
                modLookup = lookup;
            }
            return lookup.included();
        }

        private record ModLookup(Platform platform, boolean included) {}
    }
}
