package aoc2020

import readInput

import java.math.BigInteger

fun main() {

    fun passports(batchPassports: List<String>): Int {

        var count = 0
        val requiredFields = listOf("byr:", "iyr:", "eyr:", "hgt:", "hcl:", "ecl:", "pid:")

        val mergedList = mutableListOf<String>()
        var currentGroup = StringBuilder()

        for (line in batchPassports) {
            if (line.isBlank()) {
                // Add the current group to the merged list
                mergedList.add(currentGroup.toString())
                // Reset the current group for the next iteration
                currentGroup = StringBuilder()
            } else {
                // Append the non-blank line to the current group
                currentGroup.append(line)
            }
        }

        // Add the last group if the original list doesn't end with a blank line
        if (currentGroup.isNotEmpty()) {
            mergedList.add(currentGroup.toString())
        }

        mergedList.forEach {
            val passport = it
            var valid = true
            requiredFields.forEach {
                if (!passport.contains(it)) valid = false
            }
            if (valid) count++
        }

        return count
    }

    fun part1(input: List<String>): Int {

        return passports(input)
    }

    fun part2(input: List<String>): Int {


        return 0
    }


    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2020/Day04_test")
    val testInput2 = readInput("aoc2020/Day04_test")
    check(part1(testInput1) == 2)
    check(part2(testInput2) == 30)

    // print solutions
    val input = readInput("aoc2020/Day04")
    println(part1(input))
    println(part2(input))
}