import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun part1(input: List<String>): Int {
        var result = 0
        for (row in 0..<input.size) {
            for (col in 0..<input[row].length) {
                if (input[row][col] == '#') {
                    var s = 1
                    while (row + s < input.size && col + s < input[row].length) {
                        if (input[row + s][col] == '#') {
                            if (input[row][col + s] == '#') {
                                if (input[row + s][col + s] == '#') {
                                    result += 1
                                }
                            }
                        }
                        s += 1
                    }
                }
            }
        }
        return result
    }

    fun part2(input: List<String>): Int {
        var result = 0
        for (row in 0..<input.size) {
            for (col in 0..<input[row].length) {
                if (input[row][col] == '#') {
                    for (r in 0..<input.size - row) {
                        for (c in 1..<input[row].length - col) {
                            if (row + r >= 0 && row + r < input.size && col + c >= 0 && col + c < input[row].length &&
                                input[row + r][col + c] ==
                                '#'
                            ) {
                                if (row + c >= 0 && row + c < input.size && col - r >= 0 && col - r < input[row].length &&
                                    input[row + c][col - r] == '#'
                                ) {
                                    if (row + r + c >= 0 && row + r + c < input.size && col + c - r >= 0 &&
                                        col + c - r < input[row].length && input[row + r + c][col + c - r] == '#'
                                    ) {
                                        result += 1
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return result
    }

    // test if implementation meets criteria from the description, like:
    check(part1(readInput("03_test1")) == 1)
    check(part1(readInput("03_test2")) == 1)
    check(part1(readInput("03_test3")) == 1)
    check(part1(readInput("03_test4")) == 1)
    check(part1(readInput("03_test5")) == 2)
    check(part1(readInput("03_test6")) == 2)
    check(part1(readInput("03_test7")) == 2)
    check(part1(readInput("03_test8")) == 2)
    check(part1(readInput("03_test9")) == 5)
    check(part1(readInput("03_test10")) == 30)

    check(part2(readInput("03_test11")) == 1)
    check(part2(readInput("03_test12")) == 1)
    check(part2(readInput("03_test13")) == 1)
    check(part2(readInput("03_test14")) == 1)
    check(part2(readInput("03_test15")) == 6)
    check(part2(readInput("03_test16")) == 6)
    check(part2(readInput("03_test17")) == 5)
    check(part2(readInput("03_test18")) == 196)

    val input = readInput("03")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
