# Advent of Code

Kotlin solutions for [Advent of Code](https://adventofcode.com/).

## Project layout

- `src/aocYYYY/` contains a year's Kotlin solutions and their input files.
- `src/Utils.kt` contains helpers shared across years.

To start another year, create `src/aocYYYY/` and add a `Day01.kt`, `Day01.txt`,
and any example input files there. Use `package aocYYYY` in the Kotlin file and
`readInput("aocYYYY/Day01")` to load its input. The Gradle source set includes
new year folders automatically.

## Building and running

Open the project as a Gradle project in IntelliJ IDEA and run a day's `main`
function from the repository root. Alternatively, build from the repository
root with `./gradlew build` (or `gradlew.bat build` on Windows).

Gradle 9.9.3 runs on JDK 17 through 27, including JDK 21. The build uses a
Java 27 toolchain; Gradle automatically downloads one if it is not installed.
Kotlin currently supports bytecode up to Java 26, so both Kotlin and Java compile
to that target. Set the IntelliJ Gradle JVM to a supported JDK when syncing the
project, and set the project SDK and run-configuration JRE to JDK 27.
