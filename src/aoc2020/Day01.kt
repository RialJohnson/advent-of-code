package aoc2020

import readInput
import inputToIntList

fun main() {

    fun find2SumInList(sumTo: Int, valList: List<Int>): Pair<Int, Int> {
        valList.forEach {
            val match = sumTo - it
            if (valList.contains(match)) {
                return Pair(it, match)
            }
        }

        return Pair(0, 0).also {
            println("match not found in list")
        }
    }

    fun find3SumInList(sumTo: Int, valList: List<Int>): Triple<Int, Int, Int> {
        valList.forEach {
            val differenceToCheck = sumTo - it
            val potentialMatches = find2SumInList(differenceToCheck, valList)
            if (potentialMatches.first != 0 && potentialMatches.second != 0) {
                return Triple(it, potentialMatches.first, potentialMatches.second)
            }
        }

        return Triple(0, 0 ,0).also {
            println("match not found in list")
        }
    }

    fun part1(input: List<String>): Int {
        val intList = input.inputToIntList()
        val matchedNums = find2SumInList(2020, intList)
        return matchedNums.first * matchedNums.second
    }

    fun part2(input: List<String>): Int {
        val intList = input.inputToIntList()
        val matchedNums = find3SumInList(2020, intList)
        return matchedNums.first * matchedNums.second * matchedNums.third
    }

    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2020/Day01_test")
    val testInput2 = readInput("aoc2020/Day01_test")
    check(part1(testInput1) == 514579)
    check(part2(testInput2) == 241861950)

    // print solutions
    val input = readInput("aoc2020/Day01")
    println(part1(input))
    println(part2(input))
}