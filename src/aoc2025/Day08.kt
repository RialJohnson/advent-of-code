package aoc2025

import Point3D
import distance3D
import readInput



fun main() {

    // Helper for all unique pairs
    fun <T> List<T>.combinations2(): List<Pair<T, T>> =
        (0 until size).flatMap { i ->
            (i + 1 until size).map { j -> this[i] to this[j] }
        }

    fun <T> List<T>.combinations(size: Int): List<List<T>> {
        if (size == 0) return listOf(emptyList())
        if (this.size < size) return emptyList()
        val result = mutableListOf<List<T>>()
        for (i in indices) {
            val elem = this[i]
            val subComb = this.subList(i + 1, size).combinations(size - 1)
            if (subComb.isEmpty()) {
                if (size == 1) result.add(listOf(elem))
            } else {
                for (comb in subComb) {
                    result.add(listOf(elem) + comb)
                }
            }
        }
        return result
    }

    fun closestPairRecursive(points: List<Point3D>): Pair<Point3D, Point3D> {
        if (points.size <= 3) {
            return points.combinations2().minByOrNull { (a, b) -> distance3D(a, b) }!!
        }
        val mid = points.size / 2
        val left = points.subList(0, mid)
        val right = points.subList(mid, points.size)
        val leftPair = closestPairRecursive(left)
        val rightPair = closestPairRecursive(right)
        val d = minOf(distance3D(leftPair.first, leftPair.second), distance3D(rightPair.first, rightPair.second))
        val bestPair = if (distance3D(leftPair.first, leftPair.second) < distance3D(rightPair.first, rightPair.second)) leftPair else rightPair
        val midX = points[mid].x

        val strip = points.filter { Math.abs(it.x - midX) < d }
        var minDist = d
        var minPair = bestPair
        for (i in strip.indices) {
            for (j in i + 1 until strip.size) {
                if (Math.abs(strip[j].y - strip[i].y) >= d) break
                if (Math.abs(strip[j].z - strip[i].z) >= d) continue
                val dist = distance3D(strip[i], strip[j])
                if (dist < minDist) {
                    minDist = dist
                    minPair = strip[i] to strip[j]
                }
            }
        }
        return minPair
    }

    fun closestPair3D(points: List<Point3D>): Pair<Point3D, Point3D> {
        val sorted = points.sortedBy { it.x }
        return closestPairRecursive(sorted)
    }

    fun part1(input: List<String>): Long {

        // extract input to data structure
        val points = mutableListOf<Point3D>()
        input.forEach {
            val coords = it.split(",")
            val point = Point3D(
                x = coords[0].toInt(),
                y = coords[1].toInt(),
                z = coords[2].toInt()
            )
            points.add(point)
        }

        println(points)

        val test = closestPair3D(points)

        println(test)


        println(test)

        return 0L
    }

    fun part2(input: List<String>): Long {


        return 0L
    }




    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day08_test")
    val testInput2 = readInput("aoc2025/Day08_test")
    check(part1(testInput1) == 40L)
    // check(part2(testInput2) == 40L)

    // print solutions
    val input = readInput("aoc2025/Day08")
    // println(part1(input))
    //println(part2(input))
}