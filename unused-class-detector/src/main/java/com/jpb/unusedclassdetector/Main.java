package com.jpb.unusedclassdetector;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Please provide the path to the project to be analyzed.");
            return;
        }

        File projectDir = new File(args[0]);
        if (!projectDir.exists() || !projectDir.isDirectory()) {
            System.out.println("The provided path is not a valid directory.");
            return;
        }

        FileFinder fileFinder = new FileFinder();
        List<File> javaFiles = fileFinder.findJavaFiles(projectDir);

        ClassUsageAnalyzer classUsageAnalyzer = new ClassUsageAnalyzer();
        List<String> unusedClasses = classUsageAnalyzer.findUnusedClasses(projectDir, javaFiles);

        if (unusedClasses.isEmpty()) {
            System.out.println("No unused classes found.");
        } else {
            System.out.println("Unused classes:");
            for (String unusedClass : unusedClasses) {
                System.out.println(unusedClass);
            }
        }
    }
}
