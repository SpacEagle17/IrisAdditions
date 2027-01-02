package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.FakePlatform;
import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.backport.Backports;
import com.spaceagle17.irisadditions.core.feature.DummyFeatures;
import com.spaceagle17.irisadditions.core.feature.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UniformBackportsTest {
    private static final BiConsumer<List<String>, String> ADDER = List::add;

    @AfterEach
    void reset() {
        Mods.setPlatform(null);
    }

    private static UniformBackports<List<String>> backports() {
        Backports declared = new Backports("TEST_", "uniforms.") {
            {
                add("heavyFog");
                add("randomUniformName").includedSince(Mods.IRIS, "1.10.4");
            }

            @Override
            protected Feature setting() {
                return DummyFeatures.UNIFORMS;
            }
        };
        UniformBackports<List<String>> backports = new UniformBackports<>(declared);
        backports.add("heavyFog", ADDER);
        backports.add("randomUniformName", ADDER);
        return backports;
    }

    @Test
    void addsOnlyWhatIsNeeded() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.4+mc1.21.11"));
        List<String> names = new ArrayList<>();

        backports().addTo(names);

        assertEquals(List.of("heavyFog"), names);
    }

    @Test
    void rejectsAnUndeclaredUniform() {
        assertThrows(IllegalStateException.class, () -> backports().add("undeclared", ADDER));
    }

    @Test
    void rejectsAUniformAddedTwice() {
        assertThrows(IllegalStateException.class, () -> backports().add("heavyFog", ADDER));
    }
}
