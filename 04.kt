import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun checkKeys(
        keys: Set<String>,
        length: Int,
    ): Boolean {
        for (i in 0..<length) {
            val a = mutableSetOf<Char>()
            for (k in keys) {
                if (k[i] != '?') {
                    a.add(k[i])
                }
            }
            if (a.size > 1) return false
        }
        return true
    }

    fun checkLine(
        line: String,
        i: Int,
    ): Boolean {
        val l = line + (1..(i - line.length % i)).map { '?' }.joinToString("")
        val k = l.chunked(i).groupBy { it }.keys
        return checkKeys(k, i)
    }

    fun processLine(line: String): Int {
        for (i in 1..<line.length) {
            if (checkLine(line, i)) {
                return i
            }
        }
        return line.length
    }

    fun part1(input: List<String>): Int {
        var result = 0
        for (line in input) {
            result += processLine(line)
        }
        return result
    }

    fun part2(input: List<String>): Int = processLine(input.joinToString(""))

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("04_test")
    check(part1(testInput) == 16)
    val testInput2 = readInput("04_test2")
    check(part2(testInput2) == 16)

    val input = readInput("04")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
