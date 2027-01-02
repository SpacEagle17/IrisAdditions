package com.spaceagle17.irisadditions.core.backport;

import com.spaceagle17.irisadditions.core.FakePlatform;
import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.feature.DummyFeatures;
import com.spaceagle17.irisadditions.core.feature.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BackportsTest {
    private static final class DummyBackports extends Backports {
        private DummyBackports() {
            super("TEST_", "dummy.");
            add("camelCase_name");
            add("iris_one").includedSince(Mods.IRIS, "1.10.4");
            add("euphoria_one").includedSince(Mods.EUPHORIA_PATCHER, "1.10.0");
        }

        @Override
        protected Feature setting() {
            return DummyFeatures.UNIFORMS;
        }
    }

    @AfterEach
    void reset() {
        Mods.setPlatform(null);
        DummyFeatures.UNIFORMS.setEnabledInConfig(true);
    }

    @Test
    void definesEachOneNoInstalledModHas() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.3+mc1.21.11"));

        assertEquals(List.of("TEST_CAMEL_CASE_NAME", "TEST_IRIS_ONE", "TEST_EUPHORIA_ONE"), new DummyBackports().defines());
    }

    @Test
    void leavesOutWhatInstalledModsHave() {
        Mods.setPlatform(new FakePlatform()
                .withMod(Mods.IRIS, "1.10.4+mc1.21.11")
                .withMod(Mods.EUPHORIA_PATCHER, "1.10.0-r5.9-fabric"));
        Backports backports = new DummyBackports();

        assertEquals(List.of("TEST_CAMEL_CASE_NAME"), backports.defines());
        assertFalse(backports.isNeeded("iris_one"));
        assertFalse(backports.allIncluded());
    }

    @Test
    void needsNothingWhenTurnedOff() {
        Mods.setPlatform(new FakePlatform());
        DummyFeatures.UNIFORMS.setEnabledInConfig(false);

        assertEquals(List.of(), new DummyBackports().defines());
    }

    @Test
    void skipsTheMixinsOfOneWhichIsIncluded() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.4+mc1.21.11"));
        Backports backports = new DummyBackports();

        assertFalse(backports.allowsMixin("dummy.iris_one.SomeMixin"));
        assertTrue(backports.allowsMixin("dummy.euphoria_one.SomeMixin"));
        assertTrue(backports.allowsMixin("dummy.SharedMixin"));
        assertTrue(backports.allowsMixin("other.iris_one.SomeMixin"));
    }

    @Test
    void doesNotNeedUnknownNames() {
        Mods.setPlatform(new FakePlatform());

        assertFalse(new DummyBackports().isNeeded("other"));
    }

    @Test
    void rejectsANameAddedTwice() {
        Backports backports = new DummyBackports();

        assertThrows(IllegalStateException.class, () -> backports.add("iris_one"));
    }
}
