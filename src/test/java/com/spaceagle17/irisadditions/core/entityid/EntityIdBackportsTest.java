package com.spaceagle17.irisadditions.core.entityid;

import com.spaceagle17.irisadditions.core.FakePlatform;
import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.feature.Features;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntityIdBackportsTest {
    @AfterEach
    void reset() {
        Mods.setPlatform(null);
        Features.ENTITY_ID_BACKPORTS.setEnabledInConfig(true);
    }

    private static EntityIdBackports backports() {
        EntityIdBackports backports = new EntityIdBackports();
        backports.add("some_id");
        backports.add("iris_id").includedSince(Mods.IRIS, "1.10.4");
        backports.add("euphoria_id").includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        return backports;
    }

    private static List<String> neededIds() {
        EntityIdBackports backports = backports();
        return Stream.of("some_id", "iris_id", "euphoria_id").filter(backports::isNeeded).toList();
    }

    @Test
    void needsEachIdNoInstalledModHas() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.3+mc1.21.11"));

        assertEquals(List.of("some_id", "iris_id", "euphoria_id"), neededIds());
    }

    @Test
    void leavesOutWhatInstalledModsHave() {
        Mods.setPlatform(new FakePlatform()
                .withMod(Mods.IRIS, "1.10.4+mc1.21.11")
                .withMod(Mods.EUPHORIA_PATCHER, "1.10.0-r5.9-fabric"));

        assertEquals(List.of("some_id"), neededIds());
    }

    @Test
    void needsNothingWhenTurnedOff() {
        Mods.setPlatform(new FakePlatform());
        Features.ENTITY_ID_BACKPORTS.setEnabledInConfig(false);

        assertEquals(List.of(), neededIds());
    }

    @Test
    void doesNotNeedUnknownIds() {
        Mods.setPlatform(new FakePlatform());

        assertFalse(backports().isNeeded("other_id"));
    }

    @Test
    void rejectsAnIdAddedTwice() {
        Mods.setPlatform(new FakePlatform());
        EntityIdBackports backports = backports();

        assertThrows(IllegalStateException.class, () -> backports.add("some_id"));
    }
}
