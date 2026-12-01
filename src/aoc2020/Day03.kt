package aoc2020

import readInput


fun main() {

    fun countTrees(skiMap: List<String>): Int {
        var count = 0
        var xPos = 0
        var yPos = 0

        skiMap.forEach {
            if (xPos < it.length - 3) xPos += 3 else xPos = xPos + 3 - it.length // wrap around if we've reached the edge of the map
            if (yPos < skiMap.size - 1) yPos += 1 else return count
            if (skiMap[yPos][xPos] == '#') count++
        }

        return -1.also { "you've met with a terrible fate" }
    }

    fun countTrees2(skiMap: List<String>, xOffset: Int, yOffset: Int): Int {
        var count = 0
        var xPos = 0
        var yPos = 0

        skiMap.forEach {
            if (xPos < it.length - xOffset) xPos += xOffset else xPos = xPos + xOffset - it.length // wrap around if we've reached the edge of the map
            if (yPos < skiMap.size - yOffset) yPos += yOffset else return count
            if (skiMap[yPos][xPos] == '#') count++
        }

        return -1.also { "you've met with a terrible fate" }
    }

    fun countTreesFromManySlopes(skiMap: List<String>): Long {
        var count: Long = 1 // this val will likely be too large for an Int

        val slopes = listOf(Pair(1,1), Pair(3,1), Pair(5,1), Pair(7,1), Pair(1,2))

        slopes.forEach {
            count *= countTrees2(skiMap, it.first, it.second)
        }

        return count
    }

    fun part1(input: List<String>): Int {
        return countTrees(input)
    }

    fun part2(input: List<String>): Long {
        return countTreesFromManySlopes(input)
    }


    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2020/Day03_test")
    val testInput2 = readInput("aoc2020/Day03_test")
    check(part1(testInput1) == 7)
    check(part2(testInput2) == 336L)

    // print solutions
    val input = readInput("aoc2020/Day03")
    println(part1(input))
    println(part2(input))
}