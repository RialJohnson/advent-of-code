package aoc2025

import TreeNode
import print
import readInput
import toMutableCharArrayList

fun main() {

    class TreeNode<T>(
        val value: T,
        var children: List<TreeNode<T>> = emptyList()
    )

    fun buildNodeTree(
        grid: MutableList<CharArray>,
        row: Int,
        col: Int,
        visited: MutableSet<Pair<Int, Int>> = mutableSetOf()
    ): TreeNode<Pair<Int, Int>>? {
        val char = grid[row][col]
        if (char != 'S' && char != '^') return null

        val node = TreeNode(Pair(row, col))
        visited.add(Pair(row, col))
        val children = mutableListOf<TreeNode<Pair<Int, Int>>>()

        // Move down the beam
        var r = row + 1
        while (r < grid.size && (grid[r][col] == '|' || grid[r][col] == '^')) {
            if (grid[r][col] == '^' && !visited.contains(Pair(r, col))) {
                buildNodeTree(grid, r, col, visited)?.let { children.add(it) }
                break
            }
            r++
        }

        // Split left/right if current is '^'
        if (char == '^') {
            for (dCol in listOf(-1, 1)) {
                var c = col + dCol
                while (c in grid[row].indices && (grid[row][c] == '|' || grid[row][c] == '^')) {
                    if (grid[row][c] == '^' && !visited.contains(Pair(row, c))) {
                        buildNodeTree(grid, row, c, visited)?.let { children.add(it) }
                        break
                    }
                    c += dCol
                }
            }
        }

        node.children = children
        return node
    }

    fun printTree(node: TreeNode<Pair<Int, Int>>, indent: String = "") {
        println("$indent${node.value}")
        node.children.forEach { child ->
            printTree(child, indent + "  ")
        }
    }

    fun part1(input: List<String>): Long {
        var totalSplit = 0L
        val grid = input.toMutableCharArrayList()

        println("initial grid")
        grid.print()

        grid.forEachIndexed { index, row ->
            if (index != 0) { // do nothing on first row, since we can't access row above
                row.forEachIndexed { colIndex, char ->

                    if (grid[index - 1][colIndex] == 'S') { // S is above
                        grid[index][colIndex] = '|'
                    }

                    if (grid[index - 1][colIndex] == '|') { // | is above
                        if (char == '.') { // in free space, beam moves straight down
                            grid[index][colIndex] = '|'
                        }

                        if (char == '^') { // split to left and right on splitters
                            grid[index][colIndex - 1] = '|'
                            grid[index][colIndex + 1] = '|'
                            totalSplit++
                        }
                    }
                }
            }
        }

        println("final grid")
        grid.print()

        return totalSplit
    }

    fun part2(input: List<String>): Long {
        var timelines = 0L
        val grid = input.toMutableCharArrayList()

        println("initial grid")
        grid.print()

        var sIndex = 0
        grid.first().forEachIndexed { index, char ->
            if (char == 'S') {
                sIndex = index
            }
        }

        printTree(buildNodeTree(grid, 0, sIndex)!!)

        grid.forEachIndexed { index, row ->
            if (index != 0) { // do nothing on first row, since we can't access row above
                row.forEachIndexed { colIndex, char ->

                    if (grid[index - 1][colIndex] == 'S') { // S is above
                        grid[index][colIndex] = '|'
                    }

                    if (grid[index - 1][colIndex] == '|') { // | is above
                        if (char == '.') { // in free space, beam moves straight down
                            grid[index][colIndex] = '|'
                        }

                        if (char == '^') { // split to left and right on splitters
                            if (grid[index][colIndex - 1] != '|') {
                                grid[index][colIndex - 1] = '|'
                                timelines++
                            }

                            if (grid[index][colIndex + 1] != '|') {
                                grid[index][colIndex + 1] = '|'
                                timelines++
                            }
                        }
                    }
                }
            }
        }

        println("final grid")
        grid.print()

        println(timelines)

        return timelines
    }




    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2025/Day07_test")
    val testInput2 = readInput("aoc2025/Day07_test")
    // check(part1(testInput1) == 21L)
    check(part2(testInput2) == 40L)

    // print solutions
    val input = readInput("aoc2025/Day07")
    println(part1(input))
    //println(part2(input))
}