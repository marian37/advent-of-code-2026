import java.io.File

fun main() {
    val sums =
        buildList {
            for (i in 0..15000000) {
                if (i == 0) add(0L) else add(this[i - 1] + i - 1L)
            }
        }
    val cache = mutableMapOf<Long, Char>()

    fun readInput(name: String) = File("$name.txt").readLines()

    fun processInput(input: List<String>): Triple<String, Int, Int> {
        val seed = input[0].split(" ").last()
        val start = Integer.parseInt(input[1].split(" ").last())
        val len = Integer.parseInt(input[2].split(" ").last())
        return Triple(seed, start, len)
    }

    fun seek(
        seed: String,
        position: Long,
    ): Char {
        if (position < seed.length) {
            return seed[position.toInt()]
        }
        val cached = cache[position]
        if (cached != null) return cached
        val s = position - seed.length
        var n = 0
        while (sums[n + 1] <= s) n += 1
        val i = s - sums[n]
        // println("$position N $n I $i")
        val value = seek(seed, n + n - i - 2)
        cache[position] = value
        return value
    }

    fun part1(input: List<String>): String {
        val (seed, start, len) = processInput(input)
        var n = 1
        var password = MutableList(seed.length) { id -> seed[id] }
        while (password.size < start + len) {
            for (i in n downTo 1) {
                password.add(password[n - 2 + i])
            }
            n += 1
        }
        return password.slice(start - 1..<start - 1 + len).joinToString("")
    }

    fun part2(input: List<String>): String {
        cache.clear()
        val (seed, start, len) = processInput(input)
        val updatedStart = start + 100000000000000
        var result = ""
        for (i in 0..<len) {
            result += seek(seed, updatedStart + i - 1)
        }
        return result
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("08_test")
    check(part1(testInput) == "dceacbed")
    check(part2(testInput) == "edebcaac")

    val input = readInput("08")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
