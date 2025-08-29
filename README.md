# Java Unused Class Detector

This project is a simple tool to detect unused classes in a Java project.

## About the Project

The `unused-class-detector` is a command-line tool that analyzes a given Java project and identifies classes that are not used anywhere in the codebase. It works by parsing the Java source files and building a dependency graph to determine which classes are referenced by other classes.

## Dependencies

The project uses the following dependencies:

*   **JUnit 5**: For testing purposes.
*   **JavaParser**: For parsing Java source code and building the abstract syntax tree.

## How to Run

To run the unused class detector, you need to have Maven installed. Then, you can run the following command from the root of the `unused-class-detector` project:

```bash
mvn exec:java -Dexec.mainClass="com.jpb.unusedclassdetector.Main" -Dexec.args="<path_to_your_project>"
```

Replace `<path_to_your_project>` with the absolute path to the Java project you want to analyze.

For example, to analyze the `dummy-project` included in this repository, you can run the following command:

```bash
mvn exec:java -Dexec.mainClass="com.jpb.unusedclassdetector.Main" -Dexec.args="<path_to_your_project>"
```
