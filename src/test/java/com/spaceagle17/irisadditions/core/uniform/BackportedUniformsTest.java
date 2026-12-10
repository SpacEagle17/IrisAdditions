package com.spaceagle17.irisadditions.core.uniform;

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
        assertEquals(new TreeSet<>(BackportedUniforms.all().keySet()), added);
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
