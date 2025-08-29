package com.jpb.unusedclassdetector;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassUsageAnalyzer {

    public List<String> findUnusedClasses(File projectDir, List<File> javaFiles) throws IOException {
        Map<String, Boolean> classUsage = new HashMap<>();
        List<String> classNames = new ArrayList<>();

        for (File file : javaFiles) {
            String className = getClassName(file);
            classNames.add(className);
            classUsage.put(className, false);
        }

        for (File file : javaFiles) {
            String content = new String(Files.readAllBytes(file.toPath()));
            String currentClassName = getClassName(file);

            if (content.contains("public static void main(String[] args)")) {
                classUsage.put(currentClassName, true);
            }

            for (String otherClassName : classNames) {
                if (!currentClassName.equals(otherClassName)) {
                    // \\s: a whitespace character (e.g., MyClass myObject;)
                    // \\.: a literal dot (e.g., MyClass.staticMethod();)
                    // \\(: a literal opening parenthesis (e.g., new MyClass();)
                    Pattern pattern = Pattern.compile("\\b" + Pattern.quote(otherClassName) + "\\b[\\s\\.\\(]");
                    Matcher matcher = pattern.matcher(content);
                    if (matcher.find()) {
                        classUsage.put(otherClassName, true);
                    }
                }
            }
        }

        List<String> unusedClasses = new ArrayList<>();
        for (Map.Entry<String, Boolean> entry : classUsage.entrySet()) {
            if (!entry.getValue()) {
                unusedClasses.add(entry.getKey());
            }
        }

        return unusedClasses;
    }

    private String getClassName(File file) {
        String fileName = file.getName();
        return fileName.substring(0, fileName.lastIndexOf("."));
    }
}