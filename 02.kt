import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    val pattern = "roygbv"

    fun distance(
        from: Char,
        to: Char,
    ): Int {
        val f = pattern.indexOf(from)
        val t = pattern.indexOf(to)
        val dist = t - f
        return if (dist > 0) dist else dist + pattern.length
    }

    fun maxDistance(
        from: Char,
        program: Set<Char>,
    ): Pair<Char, Int> {
        var result = Pair('.', 0)
        for (p in program) {
            val d = distance(from, p)
            if (d > result.second) {
                result = Pair(p, d)
            }
        }
        return result
    }

    fun part1(input: List<String>): Int {
        var result = 0
        for (w in ("r" + input.first()).windowed(2)) {
            result += distance(w[0], w[1])
        }
        return result
    }

    fun part2(input: List<String>): Int {
        var from = 'r'
        val program =
            input
                .first()
                .groupingBy { it }
                .eachCount()
                .toMutableMap()
        var result = 0
        while (program.size > 0) {
            val (to, len) = maxDistance(from, program.keys)
            result += len
            result += 6 * (program[to]?.dec() ?: 0)
            program.remove(to)
            from = to
        }
        return result
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("02_test")
    check(part1(testInput.slice(0..0)) == 16)
    check(part1(testInput.slice(1..1)) == 11)
    check(part1(testInput.slice(2..2)) == 30)
    check(part1(testInput.slice(3..3)) == 35)

    val testInput2 = readInput("02_test2")
    check(part2(testInput2.slice(0..0)) == 32)
    check(part2(testInput2.slice(1..1)) == 33)
    check(part2(testInput2.slice(2..2)) == 55)
    check(part2(testInput2.slice(3..3)) == 103)

    val input = readInput("02")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
