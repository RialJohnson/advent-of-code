package aoc2026

import multiplyValsString
import readInput
import sortMapByAscending
import sortMapByDescending

fun main() {

    fun part1(input: List<String>): Int {
        val counts = mutableMapOf<String, Int>()

        input.forEach { id ->
            if (counts.contains(id)) {
                counts[id] = counts[id]!! + 1
            } else counts[id] = 1

        }

        val sorted = counts.sortMapByDescending()
        val firstThree = sorted.keys.toList().slice((0..2))

        return multiplyValsString(firstThree)
    }

    // identical to part 1 except we look at the three least common (the other side of the sorted map)
    fun part2(input: List<String>): Int {
        val counts = mutableMapOf<String, Int>()

        input.forEach { id ->
            if (counts.contains(id)) {
                counts[id] = counts[id]!! + 1
            } else counts[id] = 1

        }

        val sorted = counts.sortMapByAscending()
        val firstThree = sorted.keys.toList().slice((0..2))

        return multiplyValsString(firstThree)
    }


    val testInput1 = readInput("aoc2026/Day01_test")
    val testInput2 = readInput("aoc2026/Day01_test")
    check(part1(testInput1) == 186276)
    check(part2(testInput2) == 193050)
    val input = readInput("aoc2026/Day01")
    println(part1(input))
    println(part2(input))
}