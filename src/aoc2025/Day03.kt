package aoc2025

import charToInt
import highestIntAndIndex
import readInput

const val JOLTAGE_DIGITS = 12

fun main() {

    fun part1(input: List<String>): Long {
        var joltageSum = 0L

        input.forEach { bank ->
            var highestBattery = 0
            var secondHighestBattery = 0
            var index = 0
            bank.forEachIndexed { slot, battery ->
                if (battery.charToInt() > highestBattery && slot < bank.length - 1) {
                    highestBattery = battery.charToInt()
                    index = slot
                }
            }

            val remainingBank = bank.substring(index + 1)
            remainingBank.forEachIndexed { slot, battery ->
                if (battery.charToInt() > secondHighestBattery) {
                    secondHighestBattery = battery.charToInt()
                }
            }

            val highestJoltage = "${highestBattery}${secondHighestBattery}".toLong()
            joltageSum += highestJoltage
        }

        return joltageSum
    }

    fun part2(input: List<String>): Long {
        var joltageSum = 0L

        input.forEach { bank ->
            val highestBatteryList = mutableListOf<Int>()
            var index = 0

            var currentBank = bank
            for (slot in currentBank.indices) {
                val battery = currentBank[slot]
                val sizeToEnd = currentBank.substring(slot).length // how many chars until end of string
                val endBuffer = JOLTAGE_DIGITS - highestBatteryList.size - 1// once we hit this many chars left, we must take any char to have enough
                val notEnoughCharsLeft = sizeToEnd <= endBuffer

                if (notEnoughCharsLeft) { // we must just take every remaining char
                    highestBatteryList.add(battery.charToInt())
                    index = slot
                    currentBank = currentBank.substring(index)
                } else {
                    val highestCharPool = currentBank.substring(slot, currentBank.length - endBuffer)
                    val highest = highestCharPool.highestIntAndIndex() ?: throw error("couldn't find highest")
                    highestBatteryList.add(highest.first)
                    index = highest.second
                    currentBank = currentBank.substring(index)
                }
                if (highestBatteryList.size == JOLTAGE_DIGITS) break
            }

            joltageSum += highestBatteryList.joinToString("") { it.toString() }.toLong()
        }

        return joltageSum
    }



    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day03_test")
    val testInput2 = readInput("aoc2025/Day03_test")
    check(part1(testInput1) == 357L)
    check(part2(testInput2) == 3121910778619L)

    // print solutions
    val input = readInput("aoc2025/Day03")
    println(part1(input))
    println(part2(input))
}