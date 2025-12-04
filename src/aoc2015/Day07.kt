fun main() {
    fun part1(input: List<String>): Int {
        var stringLiteralCount = 0
        var memoryCount = 0


        input.forEach {
            stringLiteralCount += it.length

            var removedQuotes = it.drop(1).dropLast(1) // removes the quotes from beginning and end of string
            val hexToReplace = Regex("""\\x..""").findAll(removedQuotes).map { it.value to it.range }.toList()

            println("before removal: $removedQuotes")
            println(hexToReplace)
            val test = hexToAscii(removedQuotes)
            println(test)
            hexToReplace.forEach {
                val hexValue = it.first
                val range = it.second

                val converted = hexToAscii(hexValue)

                removedQuotes = removedQuotes.replaceRange(range, converted)
            }
            println("after removal: $removedQuotes")

            println(removedQuotes)

            // println(hexToReplace)
            val replaceHexChars = removedQuotes.replace(Regex("""\\x.."""), "X")
            val replaceEscapes = replaceHexChars.replace("""\"""", """"""").replace("""\\""", """\""")

            println(replaceEscapes)
            memoryCount += replaceEscapes.length
        }

        println("string literal count: $stringLiteralCount, memory count: $memoryCount")
        return stringLiteralCount - memoryCount
    }

    fun part2(input: List<String>): Int {

        return -1
    }

    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("aoc2015/Day07_test1")
    check(part1(testInput1) == 12)

    // print solutions
    val input = readInput("aoc2015/Day07")
    println(part1(input))
    println(part2(input))
}

fun hexToAscii(hexStr: String): String {

    val startOfHex = hexStr.indexOf("\\x")
    val substring = hexStr.substring(startOfHex, startOfHex + 4)
    val regString = substring.substring(2, 4).toInt(16).toChar().toString()
    val res = hexStr.replaceFirst(substring, regString, false)
    if (res.contains("\\x")) {
        return hexToAscii(res)
    }
    return res
}