import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun process(
        numbers: Set<Int>,
        input: List<String>,
        part2: Boolean = false,
    ): Set<Int> {
        val availableNumbers = mutableSetOf<Int>()
        availableNumbers.addAll(numbers)
        for (n in numbers) {
            for (line in input) {
                val num =
                    when {
                        line == "[bksp]" -> {
                            n / 10
                        }

                        line == "[oct]" -> {
                            Integer.parseInt(Integer.toString(n, 8))
                        }

                        line[1] == '*' -> {
                            n * Integer.parseInt(line.slice(2..<line.length - 1))
                        }

                        line[1] == '/' -> {
                            n / Integer.parseInt(line.slice(2..<line.length - 1))
                        }

                        line[2] == '-' -> {
                            Integer.parseInt(n.toString().replace(line[1], line[4]))
                        }

                        else -> {
                            if (n == 0) {
                                Integer.parseInt(line.slice(1..<line.length - 1))
                            } else {
                                Integer.parseInt(n.toString() + line.slice(1..<line.length - 1))
                            }
                        }
                    }
                if (!part2 || num < 10000) {
                    availableNumbers.add(num)
                }
            }
        }
        return availableNumbers
    }

    fun part1(input: List<String>): Int {
        var availableNumbers = setOf(0)
        repeat(3) {
            availableNumbers = process(availableNumbers, input[0].split(" "))
        }
        return availableNumbers.sum()
    }

    fun part2(input: List<String>): Int {
        var availableNumbers = setOf(0)
        while (true) {
            val newAvailableNumbers = process(availableNumbers, input[0].split(" "), true)
            if (newAvailableNumbers.size == availableNumbers.size) {
                return newAvailableNumbers.sum()
            }
            availableNumbers = newAvailableNumbers
        }
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("05_test")
    check(part1(testInput) == 4268)
    check(part2(testInput) == 35332647)

    val input = readInput("05")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
