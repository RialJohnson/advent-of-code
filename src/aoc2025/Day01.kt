package aoc2025

import readInput

fun main() {

    fun part1(input: List<String>): Int {
        var clicker = 50
        var password = 0
        input.forEach {
            val direction = it.first()
            val value = it.drop(1).toInt()
            if (direction == 'R') {
                clicker += value
                if (clicker >= 100) {
                    clicker = Math.floorMod(clicker, 100)
                }
            } else {
                var offset = clicker - value
                if (offset <= -100) {
                    offset = Math.floorMod(offset, 100)
                }
                if (offset < 0) {
                    offset = kotlin.math.abs(offset)
                    clicker = 100 - offset
                } else clicker = offset
            }
            if (clicker == 0) password++
        }
        return password
    }

    fun part2(input: List<String>): Int {
        var clicker = 50
        var password = 0
        input.forEach {
            val direction = it.first()
            val value = it.drop(1).toInt()
            println("$direction $value")
            if (direction == 'R') { // turning right
                val landedOn = clicker + value

                if (landedOn < 100) { // then we did not pass zero
                    clicker = landedOn
                } else if (landedOn == 100) { // reset to exactly zero
                    clicker = 0
                    password++
                } else { // we passed zero multiple times
                    val numPassZero = landedOn / 100
                    password = password + numPassZero
                    clicker = landedOn % 100 // rest clicker
                }

            } else { // turning left
                val landedOn = clicker - value
                if (landedOn > 0) { // then we did not pass zero
                    clicker = landedOn
                } else if (landedOn == 0) { // reset to exactly zero
                    clicker = 0
                    password++
                } else { // we passed zero or are starting on zero
                    var numPassZero = (kotlin.math.abs(landedOn) / 100) + 1 // add one since -100 < x < 0 also passes zero once
                    if (clicker == 0) numPassZero-- // if we started on zero, correct an overcounting by 1
                    password = password + numPassZero
                    clicker = (landedOn % 100 + 100) % 100 // wraps negative values to correct clicker location
                }
            }
        }
        return password
    }


    val testInput1 = readInput("aoc2025/Day01_test")
    val testInput2 = readInput("aoc2025/Day01_test")
    check(part1(testInput1) == 3)
    check(part2(testInput2) == 6)
    val input = readInput("aoc2025/Day01")
    println(part1(input))
    println(part2(input))
}