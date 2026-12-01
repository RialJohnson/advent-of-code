package aoc2020

import readInput


fun main() {

    fun getRules(rules: String): Triple<Int, Int, Char> {
        val numOccurences = rules.split(" ").first()
        val letter = rules.split(" ").last()
        val minOccurences = numOccurences.split("-").first().toInt()
        val maxOccurences = numOccurences.split("-").last().toInt()

        return Triple(minOccurences, maxOccurences, letter.first())
    }

    fun findValidPasswords(passwords: List<String>): Int {
        var count = 0

        passwords.forEach {
            val rules = getRules(it.split(":").first())
            val min = rules.first
            val max = rules.second
            val letter = rules.third

            val password = it.split(":").last()
            val numOccurences = password.filter { it == letter }.count()

            if (numOccurences >= min && numOccurences <= max) count++
        }


        return count
    }

    fun findValidPasswords2(passwords: List<String>): Int {
        var count = 0

        passwords.forEach {
            val rules = getRules(it.split(": ").first())
            val min = rules.first
            val max = rules.second
            val letter = rules.third

            val password = it.split(": ").last()

            var isValid = false
            if (password[min - 1] == letter) isValid = !isValid
            if (password[max - 1] == letter) isValid = !isValid

            if (isValid) count++
        }

        return count
    }

    fun part1(input: List<String>): Int {
        return findValidPasswords(input)
    }

    fun part2(input: List<String>): Int {
        return findValidPasswords2(input)
    }

    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2020/Day02_test")
    val testInput2 = readInput("aoc2020/Day02_test")
    check(part1(testInput1) == 2)
    check(part2(testInput2) == 1)

    // print solutions
    val input = readInput("aoc2020/Day02")
    println(part1(input))
    println(part2(input))
}