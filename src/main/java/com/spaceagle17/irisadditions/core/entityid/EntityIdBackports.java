package com.spaceagle17.irisadditions.core.entityid;

import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.feature.Features;

import java.util.HashMap;
import java.util.Map;

// Hardcoded entity IDs which only some Iris versions have, or none at all
public final class EntityIdBackports {
    private final Map<String, Backport> byName = new HashMap<>();

    public Backport add(String name) {
        Backport backport = new Backport();
        if (byName.putIfAbsent(name, backport) != null) {
            throw new IllegalStateException("Duplicate entity ID: " + name);
        }
        return backport;
    }

    // False for IDs which were not added on this version
    public boolean isNeeded(String name) {
        Backport backport = byName.get(name);
        return backport != null && !backport.included && Features.ENTITY_ID_BACKPORTS.isEnabled();
    }

    public static final class Backport {
        private boolean included;

        // Checked right away, as the installed mods do not change
        public Backport includedSince(String modId, String version) {
            included |= Mods.isModAtLeast(modId, version);
            return this;
        }
    }
}
