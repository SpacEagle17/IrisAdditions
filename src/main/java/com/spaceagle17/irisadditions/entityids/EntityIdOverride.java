package com.spaceagle17.irisadditions.entityids;

import com.spaceagle17.irisadditions.core.entityid.EntityIdBackports;
import com.spaceagle17.irisadditions.core.log.Log;
import it.unimi.dsi.fastutil.objects.Object2IntFunction;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.irisshaders.iris.shaderpack.materialmap.WorldRenderingSettings;
import net.irisshaders.iris.uniforms.CapturedRenderingState;

// Gives what is being rendered one of the hardcoded entity IDs. Only used on the render thread
public final class EntityIdOverride {
    private final EntityIdBackports backports;
    private final String name;
    private final NamespacedId id;
    private boolean changed;
    private int previous;
    private boolean logged;

    private static void debugLog(String message) {
        Log.debug("[EntityIdOverride] " + message);
    }

    EntityIdOverride(EntityIdBackports backports, String name) {
        this.backports = backports;
        this.name = name;
        this.id = new NamespacedId("minecraft", name);
    }

    private Object2IntFunction<NamespacedId> entityIds() {
        return backports.isNeeded(name) ? WorldRenderingSettings.INSTANCE.getEntityIds() : null;
    }

    public boolean isActive() {
        return entityIds() != null;
    }

    // True if the current ID changed
    public boolean begin() {
        Object2IntFunction<NamespacedId> entityIds = entityIds();
        if (changed || entityIds == null) return false;
        previous = CapturedRenderingState.INSTANCE.getCurrentRenderedEntity();
        set(entityIds.applyAsInt(id));
        changed = true;
        return true;
    }

    // Also called where there was no begin()
    public void end() {
        if (!changed) return;
        CapturedRenderingState.INSTANCE.setCurrentEntity(previous);
        changed = false;
    }

    // Replaces the ID of the entity, so only if the shaderpack lists this one. Iris resets it afterwards
    public void setIfListed() {
        Object2IntFunction<NamespacedId> entityIds = entityIds();
        if (entityIds != null && entityIds.containsKey(id)) set(entityIds.getInt(id));
    }

    private void set(int value) {
        CapturedRenderingState.INSTANCE.setCurrentEntity(value);
        if (!logged) {
            logged = true;
            debugLog("Using " + name + " = " + value);
        }
    }
}
