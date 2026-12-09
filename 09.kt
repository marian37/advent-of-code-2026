import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun processInput(input: List<String>): MutableList<MutableList<Char>> =
        MutableList(input.size + 2) { row ->
            MutableList(input[0].length + 2) { col ->
                if (row == 0 || row == input.size + 1 || col == 0 || col == input[0].length + 1) {
                    '#'
                } else {
                    input[row - 1][col - 1]
                }
            }
        }

    val directions = listOf(Pair(-1, 0), Pair(0, -1), Pair(1, 0), Pair(0, 1))
    val nonblocking = listOf(listOf('|', 'F', '7'), listOf('-', 'L', 'F'), listOf('|', 'J', 'L'), listOf('-', 'J', '7'))

    fun deduce(
        grid: List<List<Char>>,
        row: Int,
        col: Int,
    ): Char? {
        val available = mutableListOf<Int>()
        val dots = mutableListOf<Int>()
        for (i in directions.indices) {
            val (dr, dc) = directions[i]
            if (grid[row + dr][col + dc] in nonblocking[i]) available.add(i)
            if (grid[row + dr][col + dc] == '.') dots.add(i)
        }
        val mixed = (available + dots).sorted()
        if (available.size == 2) {
            return when (available[0]) {
                0 -> {
                    when (available[1]) {
                        1 -> 'J'
                        2 -> '|'
                        3 -> 'L'
                        else -> null
                    }
                }

                1 -> {
                    if (available[1] == 2) '7' else '-'
                }

                2 -> {
                    'F'
                }

                else -> {
                    null
                }
            }
        }
        if (mixed.size == 2) {
            return when (mixed[0]) {
                0 -> {
                    when (mixed[1]) {
                        1 -> 'J'
                        2 -> '|'
                        3 -> 'L'
                        else -> null
                    }
                }

                1 -> {
                    if (mixed[1] == 2) '7' else '-'
                }

                2 -> {
                    'F'
                }

                else -> {
                    null
                }
            }
        }
        return null
    }

    fun calculate(grid: List<List<Char>>): Long {
        val base = mapOf('|' to 2L, '-' to 3L, 'F' to 5L, '7' to 7L, 'L' to 11L, 'J' to 13L)
        var result = 0L
        for (row in grid.indices) {
            for (col in grid[row].indices) {
                result += (base[grid[row][col]] ?: 0L) * (1 + (row - 1) + 1000 * (col - 1))
            }
        }
        return result
    }

    fun part1(input: List<String>): Long {
        val grid = processInput(input)
        val toCheck = mutableSetOf<Pair<Int, Int>>()
        for (r in 1..<grid.size - 1) {
            for (c in 1..<grid[r].size - 1) {
                if (grid[r][c] == '.') {
                    val deduced = deduce(grid, r, c)
                    if (deduced != null) {
                        grid[r][c] = deduced
                        for ((a, b) in directions) {
                            if (grid[r + a][c + b] == '.') toCheck.add(Pair(r + a, c + b))
                        }
                    }
                }
            }
        }
        while (toCheck.size > 0) {
            val curr = toCheck.last()
            val (r, c) = curr
            toCheck.remove(curr)
            if (grid[r][c] == '.') {
                val deduced = deduce(grid, r, c)
                if (deduced != null) {
                    grid[r][c] = deduced
                    for ((a, b) in directions) {
                        if (grid[r + a][c + b] == '.') toCheck.add(Pair(r + a, c + b))
                    }
                }
            }
        }
        // for (line in grid) {
        //     println(line.joinToString(""))
        // }
        return calculate(grid)
    }

    fun part2(input: List<String>): Int = 0

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("09_test")
    check(part1(testInput) == 1853455L)
    // check(part2(testInput) == 2663193L)

    val input = readInput("09")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
