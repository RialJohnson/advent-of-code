import java.io.File
import java.math.BigInteger
import java.security.MessageDigest
import kotlin.math.pow
import kotlin.math.sqrt

// checks if the unique chars are the exact same in a string, regardless of order
fun String.charsAreTheSame(stringToMatch: String): Boolean {
    return this.toList().containsAll(stringToMatch.toList()) && this.length == stringToMatch.length
}

fun get2DMutableIntList(input: List<String>): MutableList<MutableList<Int>> {
    val intList = mutableListOf<MutableList<Int>>()
    input.forEach {
        val thisLine = mutableListOf<Int>()
        it.forEach { char ->
            thisLine.add(char.toString().toInt())
        }
        intList.add(thisLine)
    }
    return intList
}

fun getIntList(stringList: List<String>): List<Int> {
    val intList = mutableListOf<Int>()
    stringList.forEach {
        intList.add(it.toInt())
    }

    return intList
}

// helpers
fun sumVals(valList: List<Int>): Int {
    var total = 0
    valList.forEach {
        total += it
    }

    return total
}

fun multiplyVals(valList: List<Int>): Int {
    var total = 1
    valList.forEach {
        total *= it
    }

    return total
}


// helpers
fun sumValsString(valList: List<String>): Int {
    val intList = mutableListOf<Int>()

    valList.forEach {
        intList.add(it.toInt())
    }

    return sumVals(intList)
}

// helpers
fun multiplyValsString(valList: List<String>): Int {
    val intList = mutableListOf<Int>()

    valList.forEach {
        intList.add(it.toInt())
    }

    return multiplyVals(intList)
}


fun flipBinary(binaryString: String): String {
    val flippedBinary = java.lang.StringBuilder()

    binaryString.forEach {
        if (it == '0') flippedBinary.append('1') else flippedBinary.append('0')
    }

    return flippedBinary.toString()
}

fun String.binaryToDecimal(): Int = Integer.parseInt(this, 2)

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = File("src", "$name.txt").readLines()

/**
 * Converts string to md5 hash.
 */
fun String.md5(): String = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray())).toString(16)

// keeps leading zeros
fun String.toMD5(): String {
    val md = MessageDigest.getInstance("MD5")
    val digest = md.digest(this.toByteArray()) // Compute the hash
    return digest.joinToString("") { "%02x".format(it) } // Convert bytes to hex string
}

fun String.splitToLongList(): List<Long> {
    return this.trim().split("\\s+".toRegex()).map { it.toLong() }
}

fun String.splitToIntList(): List<Int> {
    return this.trim().split("\\s+".toRegex()).map { it.toInt() }
}

fun List<Int>.mergeToOneString(): String {
    var oneString = ""
    this.forEach {
        oneString += it.toString()
    }
    return oneString
}

fun Char.charToInt(): Int {
    return this.toString().toInt()
}

// calculates the greatest common denominator of two numbers
fun gcd(a: Long, b: Long): Long {
    return if (b == 0L) a else gcd(b, a % b)
}

// calculates the least common multiple of two numbers
fun lcm(a: Long, b: Long): Long {
    return if (a == 0L || b == 0L) 0L else (a * b) / gcd(a, b)
}

// calculates the least common multiple of a list of ints
fun List<Int>.calculateLCM(): Long {
    return this.fold(1) { acc, num ->
        lcm(acc, num.toLong())
    }
}

fun List<String>.inputToIntList(): List<Int> {
    val intList = mutableListOf<Int>()
    this.forEach {
        intList.add(it.toInt())
    }
    return intList
}

// get 2d array of chars from List<String>
fun List<String>.to2dCharArray(): List<List<Char>> = this.map { it.toList() }

fun List<List<Any>>.print2DArray() {
    this.forEach { row ->
        println(row)
    }
}

fun findDivisors(n: Int): List<Int> {
    val divisors = mutableSetOf<Int>()
    val limit = kotlin.math.sqrt(n.toDouble()).toInt()
    for (i in 1..limit) {
        if (n % i == 0) {
            divisors.add(i)
            divisors.add(n / i)
        }
    }
    return divisors.sorted()
}

// pairOf(value, index)
fun String.highestIntAndIndex(): Pair<Int, Int>? {
    return this.mapIndexed { idx, c -> idx to c.charToInt() }
        .maxByOrNull { it.second }
        ?.let { it.second to it.first }
}

fun <T> List<T>.split(predicate: (T) -> Boolean): List<List<T>> {
    val result = mutableListOf<MutableList<T>>()
    var current = mutableListOf<T>()
    for (item in this) {
        if (predicate(item)) {
            if (current.isNotEmpty()) result.add(current)
            current = mutableListOf()
        } else {
            current.add(item)
        }
    }
    if (current.isNotEmpty()) result.add(current)
    return result
}

// given two ranges, it combines them if they overlap or returns both if they don't
fun combineRanges(a: Pair<Long, Long>, b: Pair<Long, Long>): List<Pair<Long, Long>> {
    val (aStart, aEnd) = a
    val (bStart, bEnd) = b

    // check if ranges overlap or touch
    return if (aEnd + 1 >= bStart && bEnd + 1 >= aStart) {
        listOf(Pair(minOf(aStart, bStart), maxOf(aEnd, bEnd)))
    } else {
        if (aStart < bStart) listOf(a, b) else listOf(b, a)
    }
}

// given a string, returns an int list of number of whitespaces between each non-whitespace char
fun String.countWhitespaceBetweenSegments(): List<Int> {
    val matches = Regex("\\s+").findAll(this).map { it.value.length }.toMutableList()
    val trailing = Regex("\\s+$").find(this)?.value?.length
    if (trailing != null && (matches.isEmpty() || trailing != matches.last())) {
        matches.add(trailing)
    }
    return matches
}

fun List<String>.toMutableCharArrayList(): MutableList<CharArray> {
    return this.map { it.toCharArray() }.toMutableList()
}

fun MutableList<CharArray>.print() {
    this.forEach { charArray ->
        println(charArray.concatToString())
    }
}

class TreeNode<T>(
    val value: T,
    val children: List<TreeNode<T>> = emptyList()
)

// depth first search of a tree
fun <T> allPathsDFS(
    node: TreeNode<T>,
    path: MutableList<T> = mutableListOf(),
    result: MutableList<List<T>> = mutableListOf()
): List<List<T>> {
    path.add(node.value)
    if (node.children.isEmpty()) {
        result.add(path.toList())
    } else {
        for (child in node.children) {
            allPathsDFS(child, path, result)
        }
    }
    path.removeAt(path.size - 1)
    return result
}

data class Point3D(
    val x: Int,
    val y: Int,
    val z: Int
)

// distance between points in 3D space (euclidean distance)
fun distance3D(a: Point3D, b: Point3D): Double {
    return sqrt(
        (a.x - b.x).toDouble().pow(2) +
        (a.y - b.y).toDouble().pow(2) +
        (a.z - b.z).toDouble().pow(2)
    )
}

fun Map<String, Int>.sortMapByDescending() = this.toList()
    .sortedByDescending { (_, value) -> value }
    .toMap()

fun Map<String, Int>.sortMapByAscending() = this.toList()
    .sortedBy { (_, value) -> value }
    .toMap()