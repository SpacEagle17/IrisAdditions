package com.spaceagle17.irisadditions.uniforms;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.fail;

// Loads the uniforms with the Minecraft and Iris jars of this version, without starting the game
class ShaderUniformsTest {
    private static List<URL> urls(String property) {
        String value = System.getProperty(property);
        if (value == null) fail("Run this test through Gradle, " + property + " is not set");
        List<URL> urls = new ArrayList<>();
        for (String path : value.split(File.pathSeparator)) {
            try {
                urls.add(Path.of(path).toUri().toURL());
            } catch (MalformedURLException e) {
                throw new IllegalStateException(e);
            }
        }
        return urls;
    }

    @Test
    void everyAddedUniformIsDeclaredInBackportedUniforms() throws Exception {
        List<URL> urls = new ArrayList<>(urls("irisAdditions.test.classes"));
        urls.addAll(urls("irisAdditions.test.targetClasspath"));
        try (URLClassLoader loader = new URLClassLoader(urls.toArray(URL[]::new), ClassLoader.getPlatformClassLoader())) {
            Class.forName(ShaderUniforms.class.getName(), true, loader);
        } catch (ExceptionInInitializerError e) {
            fail(e.getCause().getMessage(), e.getCause());
        }
    }
}
