package com.spaceagle17.irisadditions.core.uniform;

import com.spaceagle17.irisadditions.core.FakePlatform;
import com.spaceagle17.irisadditions.core.Mods;
import com.spaceagle17.irisadditions.mixin.VersionedMixins;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

// Reads the compiled uniforms instead of loading them, as that needs the game classes
class BackportedUniformsTest {
    private static final String UNIFORMS_PACKAGE = "com/spaceagle17/irisadditions/uniforms";
    private static final String BACKPORTS = Type.getInternalName(UniformBackports.class);

    @Test
    void everyAddedUniformIsDeclared() throws IOException {
        String classes = System.getProperty("irisAdditions.test.classes");
        if (classes == null) fail("Run this test through Gradle, irisAdditions.test.classes is not set");

        Set<String> added = new TreeSet<>();
        for (String directory : classes.split(File.pathSeparator)) {
            Path root = Path.of(directory, UNIFORMS_PACKAGE);
            if (!Files.isDirectory(root)) continue;
            try (Stream<Path> files = Files.walk(root)) {
                for (Path file : files.filter(f -> f.toString().endsWith(".class")).toList()) {
                    ClassNode node = new ClassNode();
                    new ClassReader(Files.readAllBytes(file)).accept(node, 0);
                    for (MethodNode method : node.methods) addedNames(method, added);
                }
            }
        }
        assertEquals(new TreeSet<>(BackportedUniforms.INSTANCE.names()), added);
    }

    // A typo in the folder name would silently keep the mixin
    @Test
    void uniformMixinFoldersAreDeclaredUniforms() {
        for (String mixin : VersionedMixins.list()) {
            String[] parts = mixin.split("\\.");
            if (!parts[0].equals("uniforms") || parts.length < 3) continue;
            assertTrue(BackportedUniforms.INSTANCE.names().contains(parts[1]), mixin);
        }
    }

    @Test
    void uniformMixinsAreSkippedOnceIrisHasTheUniform() {
        Mods.setPlatform(new FakePlatform().withMod(Mods.IRIS, "99.0.0"));

        BackportedUniforms uniforms = BackportedUniforms.INSTANCE;
        uniforms.names().forEach(name ->
                assertEquals(!uniforms.isIncluded(name), uniforms.allowsMixin("uniforms." + name + ".SomeMixin"), name));
        assertTrue(uniforms.allowsMixin("uniforms.SharedMixin"));
    }

    // The name is the last string constant before the call, the adder lambda has none
    private static void addedNames(MethodNode method, Set<String> added) {
        for (AbstractInsnNode instruction : method.instructions) {
            if (!(instruction instanceof MethodInsnNode call) || !call.owner.equals(BACKPORTS) || !call.name.equals("add")) {
                continue;
            }
            AbstractInsnNode previous = call.getPrevious();
            while (previous != null && !(previous instanceof LdcInsnNode ldc && ldc.cst instanceof String)) {
                previous = previous.getPrevious();
            }
            if (previous == null) fail("No uniform name before UniformBackports.add in " + method.name);
            added.add((String) ((LdcInsnNode) previous).cst);
        }
    }
}
