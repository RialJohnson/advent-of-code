package aoc2025

import readInput

fun main() {

    fun part1(input: List<String>): Long {
        var validRoll = 0L

        input.forEachIndexed { y, row -> // y-axis


            row.forEachIndexed { x, roll ->

                if (input[y][x] == '@') {

                    var numAdjacent = 0
                    val topValid = y > 0
                    val leftValid = x > 0
                    val rightValid = x < row.length - 1
                    val bottomValid = y < input.size - 1
                    val top = y - 1
                    val left = x - 1
                    val right = x + 1
                    val bottom = y + 1

                    // top-left
                    if (topValid && leftValid) {
                        if (input[top][left] == '@') numAdjacent++
                    }

                    // top
                    if (topValid) {
                        if (input[top][x] == '@') numAdjacent++
                    }

                    // top right
                    if (topValid && rightValid) {
                        if (input[top][right] == '@') numAdjacent++
                    }

                    // left
                    if (leftValid) {
                        if (input[y][left] == '@') numAdjacent++
                    }

                    // right
                    if (rightValid) {
                        if (input[y][right] == '@') numAdjacent++
                    }

                    // bottom-left
                    if (bottomValid && leftValid) {
                        if (input[bottom][left] == '@') numAdjacent++
                    }

                    // bottom
                    if (bottomValid) {
                        if (input[bottom][x] == '@') numAdjacent++
                    }

                    // bottom right
                    if (bottomValid && rightValid) {
                        if (input[bottom][right] == '@') numAdjacent++
                    }

                    //println(numAdjacent)
                    if (numAdjacent < 4) validRoll++
                }
            }
        }

        return validRoll
    }

    fun part2(input: List<String>): Long {
        var rollsRemoved = 0L
        val toiletPaperGrid: MutableList<CharArray> = input.map { it.toCharArray() }.toMutableList()

        var anyRemoved = true
        while (anyRemoved) {
            anyRemoved = false

            toiletPaperGrid.forEachIndexed { y, row -> // y-axis


                row.forEachIndexed { x, roll ->

                    if (toiletPaperGrid[y][x] == '@') {

                        var numAdjacent = 0
                        val topValid = y > 0
                        val leftValid = x > 0
                        val rightValid = x < row.size - 1
                        val bottomValid = y < toiletPaperGrid.size - 1
                        val top = y - 1
                        val left = x - 1
                        val right = x + 1
                        val bottom = y + 1

                        // top-left
                        if (topValid && leftValid) {
                            if (toiletPaperGrid[top][left] == '@') numAdjacent++
                        }

                        // top
                        if (topValid) {
                            if (toiletPaperGrid[top][x] == '@') numAdjacent++
                        }

                        // top right
                        if (topValid && rightValid) {
                            if (toiletPaperGrid[top][right] == '@') numAdjacent++
                        }

                        // left
                        if (leftValid) {
                            if (toiletPaperGrid[y][left] == '@') numAdjacent++
                        }

                        // right
                        if (rightValid) {
                            if (toiletPaperGrid[y][right] == '@') numAdjacent++
                        }

                        // bottom-left
                        if (bottomValid && leftValid) {
                            if (toiletPaperGrid[bottom][left] == '@') numAdjacent++
                        }

                        // bottom
                        if (bottomValid) {
                            if (toiletPaperGrid[bottom][x] == '@') numAdjacent++
                        }

                        // bottom right
                        if (bottomValid && rightValid) {
                            if (toiletPaperGrid[bottom][right] == '@') numAdjacent++
                        }

                        //println(numAdjacent)
                        if (numAdjacent < 4) {
                            rollsRemoved++
                            anyRemoved = true
                            toiletPaperGrid[y][x] = 'X'
                        }
                    }
                }
            }
        }



        return rollsRemoved
    }


    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day04_test")
    val testInput2 = readInput("aoc2025/Day04_test")
    // check(part1(testInput1) == 13L)
    check(part2(testInput2) == 43L)

    // print solutions
    val input = readInput("aoc2025/Day04")
    // println(part1(input))
    println(part2(input))

}