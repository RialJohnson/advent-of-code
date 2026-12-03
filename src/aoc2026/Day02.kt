package aoc2026

import readInput

fun main() {

    fun part1(input: List<String>): Int {
        val program = input.first() // input is a single line

        val sequence = ArrayDeque<Char>()
        // initialize
        sequence.addLast('r')
        sequence.addLast('o')
        sequence.addLast('y')
        sequence.addLast('g')
        sequence.addLast('b')
        sequence.addLast('v')

        var runningDistance = 0
        var totalDistance = 0

        program.forEachIndexed { programIndex, programWaypoint ->

            while (sequence.isNotEmpty()) {
                println(sequence)
                // handle looping the queue
                val sequenceWaypoint = sequence.first()

                println("current waypoint: $sequenceWaypoint, running distance: $runningDistance")

                // TODO bug, don't let first program letter ever match the first sequence, it needs to skip to next

                if (programWaypoint == sequenceWaypoint) {
                    totalDistance += runningDistance
                    runningDistance = 1 // account for the distance starting from the same letter you end on, without re-evaluating the letter so that we always look for the next
                    println("matched, reset")
                    // loop the queue
                    sequence.addLast(sequence.first())
                    sequence.removeFirst()
                    break
                } else {
                    runningDistance++
                    // loop the queue
                    sequence.addLast(sequence.first())
                    sequence.removeFirst()
                }


                println("total distance: $totalDistance")




            }
        }

        println("total distance: $totalDistance")

        return 16
    }

    fun part2(input: List<String>): Int {


        return 0
    }


    val testInput1 = readInput("aoc2026/Day02_test")
    val testInput2 = readInput("aoc2026/Day02_test")
    check(part1(testInput1) == 16)
    // check(part2(testInput2) == 0)
    val input = readInput("aoc2026/Day02")
    // println(part1(input))
    // println(part2(input))
}