package com.jpb.unusedclassdetector;

import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimpleProjectTest {

    @Test
    public void testSimpleProject() throws IOException {
        // Create a temporary directory for the test project
        Path tempDir = Files.createTempDirectory("simple-project");
        File projectDir = tempDir.toFile();
        File srcDir = new File(projectDir, "src/main/java");
        srcDir.mkdirs();

        // Create dummy Java files
        File mainClass = new File(srcDir, "Main.java");
        Files.write(mainClass.toPath(), "public class Main { public static void main(String[] args) { new Used(); } }".getBytes());

        File usedClass = new File(srcDir, "Used.java");
        Files.write(usedClass.toPath(), "public class Used {}".getBytes());

        File unusedClass = new File(srcDir, "Unused.java");
        Files.write(unusedClass.toPath(), "public class Unused {}".getBytes());

        // Find and analyze the files
        FileFinder fileFinder = new FileFinder();
        List<File> javaFiles = fileFinder.findJavaFiles(projectDir);
        ClassUsageAnalyzer analyzer = new ClassUsageAnalyzer();
        List<String> unusedClasses = analyzer.findUnusedClasses(projectDir, javaFiles);

        // Assert that Unused is found and Used is not
        assertEquals(1, unusedClasses.size());
        assertTrue(unusedClasses.contains("Unused"));
    }
}
