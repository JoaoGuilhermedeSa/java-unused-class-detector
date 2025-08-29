package com.jpb.unusedclassdetector;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileFinder {

    public List<File> findJavaFiles(File directory) {
        List<File> javaFiles = new ArrayList<>();
        findFiles(directory, javaFiles);
        return javaFiles;
    }

    private void findFiles(File directory, List<File> javaFiles) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    findFiles(file, javaFiles);
                } else if (file.getName().endsWith(".java")) {
                    javaFiles.add(file);
                }
            }
        }
    }
}
