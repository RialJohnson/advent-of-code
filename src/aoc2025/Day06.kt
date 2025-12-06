package aoc2025

import countWhitespaceBetweenSegments
import readInput

data class MathProblems(
    var operation: Char,
    val figures: MutableList<Int>
)

// I didn't want to touch part 1 so just duplicating this
data class MathProblemsString(
    var operation: Char,
    val figures: MutableList<String>
)

fun main() {

    fun part1(input: List<String>): Long {
        val numMathProblems = input.first().split(Regex("\\s+")).filter{ it.isNotEmpty() }.map { it.toInt() }.size

        // initialize math problems list to num of math problems with default values
        val mathProblems = MutableList(numMathProblems) { MathProblems('-', mutableListOf()) }

        // extract math problems
        input.forEachIndexed { index, line ->
            if (index < input.size - 1) {
                val numbers = line.split(Regex("\\s+")).filter{ it.isNotEmpty() }.map { it.toInt() }
                numbers.forEachIndexed { numIndex, number ->
                    mathProblems[numIndex].figures.add(number)
                }
            } else {
                val operations = line.split(Regex("\\s+")).filter{ it.isNotEmpty() }
                operations.forEachIndexed { opIndex, op ->
                    mathProblems[opIndex].operation = op.first()
                }
            }
        }

        // do math problems
        var total = 0L
        mathProblems.forEach { problem ->
            if (problem.operation == '+') {
                total += problem.figures.sum()
            } else if (problem.operation == '*') {
                var product = 1L
                problem.figures.forEach {
                    product *= it
                }
                total += product
            } else {
                error("operation ${problem.operation} not supported")
            }
        }

        return total
    }

    fun part2(input: List<String>): Long {

        val operations = input.last()
        val numDigitsInEachProblem = operations.countWhitespaceBetweenSegments()
        val numMathProblems = numDigitsInEachProblem.size

        // initialize math problems list to num of math problems with default values
        val mathProblems = MutableList(numMathProblems) { MathProblemsString('-', mutableListOf()) }

        // extract math problems
        input.forEachIndexed { index, line ->
            if (index < input.size - 1) {
                val numbers = mutableListOf<String>()
                var stringIndex = 0
                numDigitsInEachProblem.forEach { numDigits ->
                    val number = line.substring(stringIndex, stringIndex + numDigits)
                    numbers.add(number)
                    stringIndex += numDigits + 1 // + 1 accounts for whitespace separating values
                }

                numbers.forEachIndexed { numIndex, number ->
                    mathProblems[numIndex].figures.add(number)
                }
            } else { // parse operations on last line
                val operations = line.split(Regex("\\s+")).filter{ it.isNotEmpty() }
                operations.forEachIndexed { opIndex, op ->
                    mathProblems[opIndex].operation = op.first()
                }
            }
        }

        // do math problems
        var total = 0L
        mathProblems.forEachIndexed { index, problem ->

            val newFigures = mutableListOf<Int>()
            var digitIndex = numDigitsInEachProblem[index] - 1
            while (digitIndex >= 0) {
                var newFigure = StringBuilder()
                problem.figures.forEachIndexed { index, it ->
                    newFigure.append(it[digitIndex]) // add the last digit of this int as a digit in the new int
                }
                digitIndex-- // move on to the next digit (from right to left)
                newFigures.add(newFigure.toString().trim().toInt())
            }

            if (problem.operation == '+') {
                total += newFigures.sum()
            } else if (problem.operation == '*') {
                var product = 1L
                newFigures.forEach {
                    product *= it
                }
                total += product
            } else {
                error("operation ${problem.operation} not supported")
            }
        }

        return total
    }


    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day06_test")
    val testInput2 = readInput("aoc2025/Day06_test")
    check(part1(testInput1) == 4277556L)
    check(part2(testInput2) == 3263827L)

    // print solutions
    val input = readInput("aoc2025/Day06")
    println(part1(input))
    println(part2(input))
}