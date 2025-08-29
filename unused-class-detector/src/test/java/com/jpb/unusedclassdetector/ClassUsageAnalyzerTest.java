package com.jpb.unusedclassdetector;

import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClassUsageAnalyzerTest {

    @Test
    public void testFindUnusedClasses() throws IOException {
        // Create a temporary directory for the test project
        Path tempDir = Files.createTempDirectory("dummy-project");
        File projectDir = tempDir.toFile();
        File srcDir = new File(projectDir, "src/main/java");
        srcDir.mkdirs();

        // Create dummy Java files
        File mainClass = new File(srcDir, "Main.java");
        Files.write(mainClass.toPath(), "public class Main { public static void main(String[] args) { UsedClass used = new UsedClass(); } }".getBytes());

        File usedClass = new File(srcDir, "UsedClass.java");
        Files.write(usedClass.toPath(), "public class UsedClass {}".getBytes());

        File unusedClass = new File(srcDir, "UnusedClass.java");
        Files.write(unusedClass.toPath(), "public class UnusedClass {}".getBytes());

        // Find and analyze the files
        FileFinder fileFinder = new FileFinder();
        List<File> javaFiles = fileFinder.findJavaFiles(projectDir);
        ClassUsageAnalyzer analyzer = new ClassUsageAnalyzer();
        List<String> unusedClasses = analyzer.findUnusedClasses(projectDir, javaFiles);

        // Assert that UnusedClass is found and UsedClass is not
        assertEquals(1, unusedClasses.size());
        assertTrue(unusedClasses.contains("UnusedClass"));
    }
}
