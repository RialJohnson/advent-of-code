package aoc2026

import readInput
import to2dCharArray

const val TREE = '#'

fun main() {

    fun part1(input: List<String>): Int {
        var numSquares = 0
        val map = input.to2dCharArray()
        val squareSize = map.size // input map is a square

        // check each tree for all possible squares in the grid where it is the top-left of the square only (to avoid double counting)
        map.forEachIndexed { yIndex, row ->
            row.forEachIndexed { xIndex, thing ->

                // it's a tree
                if (thing == TREE) {

                    // check every other position below or to the right where a valid square with this tree as a top left could be
                    for (i in 1..squareSize) {
                        if (yIndex + i < squareSize && xIndex + i < squareSize) { // prevent checking out of bounds
                            // valid square (x+i, y), (x, y+i), (x+i, y+i)
                            if (map[yIndex][xIndex + i] == TREE &&
                                map[yIndex + i][xIndex] == TREE &&
                                map[yIndex + i][xIndex + i] == TREE) {

                                numSquares++ // found a valid square
                            }
                        }
                    }
                }
            }
        }
        return numSquares
    }


    fun part2(input: List<String>): Int {
        var numSquares = 0
        val map = input.to2dCharArray()
        val squareSize = map.size // input map is a square

        // check each tree for all possible squares in the grid where it is the top-left of the square only (to avoid double counting)
        map.forEachIndexed { yIndex, row ->
            row.forEachIndexed { xIndex, thing ->

                // it's a tree
                if (thing == TREE) {

                    for (i in yIndex..<squareSize) {
                        for (j in xIndex + 1..<squareSize) {

                            // start of possible square (1 side complete)
                            if (map[i][j] == TREE) {

                                // how far we moved in each direction to find this tree
                                val xCrawl = j - xIndex
                                val yCrawl = i - yIndex

                                try {
                                    // 2 sides complete
                                    if (map[i + xCrawl][j - yCrawl] == TREE) {
                                        val side2X = j - yCrawl
                                        val side2Y = i + xCrawl
                                        try {
                                            // 3 sides complete
                                            if (map[side2Y - yCrawl][side2X - xCrawl] == TREE) {
                                                numSquares++ // last side is free since we know original starting node was tree
                                            }
                                        } catch (e: Exception) {}
                                    }
                                } catch (e: Exception) {}
                            }
                        }
                    }
                }
            }
        }
        return numSquares
    }


    val testInput1 = readInput("aoc2026/Day03_test")
    val testInput2 = readInput("aoc2026/Day03_test")
    check(part1(testInput1) == 91)
    check(part2(testInput2) == 196)
    val input = readInput("aoc2026/Day03")
    println(part1(input))
    println(part2(input))
}