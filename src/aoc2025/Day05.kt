package aoc2025

import combineRanges
import readInput
import split

fun main() {

    fun part1(input: List<String>): Long {
        var freshIngredients = 0L

        val splitInput = input.split { it == "" }
        val ranges = splitInput.first()
        val ingredientIds = splitInput.last()

        for (ingredientId in ingredientIds) {
            for (freshRange in ranges) {
                val splitRange = freshRange.split("-")
                val start = splitRange.first().toLong()
                val end = splitRange.last().toLong()

                if (ingredientId.toLong() >= start && ingredientId.toLong() <= end) {
                    freshIngredients++
                    break // only count ingredient as fresh once
                }
            }

        }

        return freshIngredients
    }

    fun part2(input: List<String>): Long {
        var freshIngredients = 0L

        val splitInput = input.split { it == "" }
        val freshRanges = splitInput.first()

        val countedRanges = mutableListOf<Pair<Long, Long>>()

        freshRanges.forEachIndexed { index, freshRange ->
            val splitRange = freshRange.split("-")
            val start = splitRange.first().toLong()
            val end = splitRange.last().toLong()

            var newRange = Pair(start, end)
            val removeList = mutableListOf<Pair<Long,Long>>()
            countedRanges.forEachIndexed { index, range ->
                val combinedRanges = combineRanges(newRange, range)

                if (combinedRanges.size == 1) { // only one list entry means we got one combined range
                    removeList.add(range) // if we combined, remove the original range since we will replace it with the larger combined range
                    newRange = combinedRanges.first()
                }
            }

            // remove absorbed ranges from list
            countedRanges.removeAll(removeList)

            // add new combined range to the list
            countedRanges.add(newRange) // add the single combined range to the new list
        }

        // count fresh ingredients by combining all ranges
        countedRanges.forEach {
            freshIngredients += it.second - it.first + 1 // + 1 to make range inclusive (5 - 3 + 1) for 3, 4, 5 in range 3-5
        }

        return freshIngredients
    }


    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day05_test")
    val testInput2 = readInput("aoc2025/Day05_test")
    check(part1(testInput1) == 3L)
    check(part2(testInput2) == 14L)

    // print solutions
    val input = readInput("aoc2025/Day05")
    println(part1(input))
    println(part2(input))

}