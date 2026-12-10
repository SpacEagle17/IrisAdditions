package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.FakePlatform;
import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.core.feature.DummyFeatures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UniformBackportsTest {
    private static final BiConsumer<List<String>, String> ADDER = List::add;

    @AfterEach
    void reset() {
        Mods.setPlatform(null);
        DummyFeatures.UNIFORMS.setEnabledInConfig(true);
    }

    private static UniformBackports<List<String>> backports() {
        Map<String, String> declared = new LinkedHashMap<>();
        declared.put("heavyFog", null);
        declared.put("randomUniformName", "1.10.4");
        UniformBackports<List<String>> backports = new UniformBackports<>(DummyFeatures.UNIFORMS, declared);
        backports.add("heavyFog", ADDER);
        backports.add("randomUniformName", ADDER);
        return backports;
    }

    private static List<String> added(UniformBackports<List<String>> backports) {
        List<String> names = new ArrayList<>();
        backports.addTo(names);
        return names;
    }

    @Test
    void addsEachUniformWithItsDefine() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.3+mc1.21.11"));

        assertEquals(List.of("heavyFog", "randomUniformName"), added(backports()));
        assertEquals(List.of("IRIS_ADDITIONS_UNIFORM_HEAVY_FOG", "IRIS_ADDITIONS_UNIFORM_RANDOM_UNIFORM_NAME"),
                backports().defines());
    }

    @Test
    void leavesOutWhatTheInstalledIrisHas() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "1.10.4+mc1.21.11"));

        assertEquals(List.of("heavyFog"), added(backports()));
        assertEquals(List.of("IRIS_ADDITIONS_UNIFORM_HEAVY_FOG"), backports().defines());
    }

    @Test
    void addsNothingWhenTurnedOff() {
        Mods.setPlatform(new FakePlatform());
        DummyFeatures.UNIFORMS.setEnabledInConfig(false);

        assertEquals(List.of(), added(backports()));
        assertEquals(List.of(), backports().defines());
    }

    @Test
    void keepsUnderscoresInDefines() {
        assertEquals("IRIS_ADDITIONS_UNIFORM_IS_SNEAKING", UniformBackports.define("is_sneaking"));
    }

    @Test
    void rejectsAnUndeclaredUniform() {
        assertThrows(IllegalStateException.class, () -> backports().add("undeclared", ADDER));
    }

    @Test
    void settingIsHiddenOnlyIfIrisHasEveryDeclaredUniform() {
        boolean noneWithoutVersion = BackportedUniforms.all().values().stream().allMatch(Objects::nonNull);

        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "99.0.0"));
        assertEquals(noneWithoutVersion, BackportedUniforms.allInIris());
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "0.0.1"));
        assertEquals(BackportedUniforms.all().isEmpty(), BackportedUniforms.allInIris());
    }

    @Test
    void rejectsAUniformAddedTwice() {
        assertThrows(IllegalStateException.class, () -> backports().add("heavyFog", ADDER));
    }
}
