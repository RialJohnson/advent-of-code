package aoc2025

import findDivisors
import readInput

fun main() {

    fun part1(input: List<String>): Long {
        val fullList = input.first()
        val idList = fullList.split(",")

        var invalidIdCount = 0L

        idList.forEach {
            val (start,end) = it.split("-")
            val startNum = start.toLong()
            val endNum = end.toLong()

            for (i in startNum..endNum) {
                val id = i.toString()
                // ids are invalid if they are repeated (if the first half and last half matches)
                val (firstHalf, lastHalf) = id.substring(0, id.length / 2) to id.substring(id.length / 2)
                if (firstHalf == lastHalf) invalidIdCount += i
            }
        }

        return invalidIdCount
    }

    fun part2(input: List<String>): Long {

        val fullList = input.first()
        val idList = fullList.split(",")

        var invalidIdCount = 0L

        idList.forEach {
            val (start,end) = it.split("-")
            val startNum = start.toLong()
            val endNum = end.toLong()

            for (i in startNum..endNum) {
                val id = i.toString()

                // the length of valid sequences must be able to divide evenly into the length of the id
                val numWaysToSplitId = findDivisors(id.length)

                for (divisor in numWaysToSplitId) {
                    val sequence = id.chunked(divisor) // list of de

                    if (sequence.size > 1 && sequence.distinct().size == 1) { // checks if all sequences are identical
                        invalidIdCount += i
                        break // if any sequence is repeated, we can add to the count and exit to avoid repeats
                    }
                }
            }
        }

        println(invalidIdCount)
        return invalidIdCount
    }



    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day02_test")
    val testInput2 = readInput("aoc2025/Day02_test")
    check(part1(testInput1) == 1227775554L)
    check(part2(testInput2) == 4174379265L)

    // print solutions
    val input = readInput("aoc2025/Day02")
    println(part1(input))
    println(part2(input))
}