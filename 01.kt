import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun processInput(input: List<String>): List<Int> {
        val numbers = mutableMapOf<Int, Int>()
        for (line in input) {
            val number = line.toInt()
            numbers[number] = numbers[number]?.inc() ?: 1
        }
        return numbers.entries.sortedByDescending { it.value }.map { it.key }
    }

    fun part1(input: List<String>): Int {
        val numbers = processInput(input)
        var result = 1
        val firstThree = numbers.take(3)
        for (n in firstThree) {
            result *= n
        }
        return result
    }

    fun part2(input: List<String>): Int {
        val numbers = processInput(input)
        var result = 1
        val lastThree = numbers.takeLast(3)
        for (n in lastThree) {
            result *= n
        }
        return result
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("01")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
