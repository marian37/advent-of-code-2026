import java.io.File

fun main() {
    fun readInput(name: String): List<List<String>> {
        val input = File("$name.txt").readLines() + ""
        val regions = mutableListOf<List<String>>()
        var last = 0
        for (i in input.indices) {
            if (input[i] == "") {
                regions.add(input.slice(last..<i))
                last = i + 1
            }
        }
        return regions
    }

    val directions = listOf(Pair(0, 1), Pair(1, 0), Pair(0, -1), Pair(-1, 0))

    fun bfs(
        region: List<String>,
        row: Int,
        col: Int,
        expected: Char,
    ): Long {
        val visited = mutableSetOf<Pair<Int, Int>>()
        val queue = ArrayDeque<Triple<Int, Int, Long>>()
        queue.add(Triple(row, col, 0L))
        while (queue.size > 0) {
            val (r, c, d) = queue.removeFirst()
            if (Pair(r, c) in visited) continue
            visited.add(Pair(r, c))
            for ((dr, dc) in directions) {
                val reg = region[r + dr][c + dc]
                if (reg == expected) return d + 1
                if (reg == '.') queue.add(Triple(r + dr, c + dc, d + 1))
            }
        }
        return Long.MAX_VALUE
    }

    fun encode(
        r: Int,
        c: Int,
    ): Int = r * 100 + c

    fun calculatePositions(
        region: List<String>,
        robots: List<Int>,
        direction: Pair<Int, Int>,
    ): List<Int> {
        val (dr, dc) = direction
        return robots.map { rob ->
            val r = rob / 100
            val c = rob % 100
            if (region[r + dr][c + dc] != '#') encode(r + dr, c + dc) else rob
        }
    }

    fun bfs2(
        region: List<String>,
        robots: List<Int>,
        shelters: List<Int>,
    ): Long {
        val visited = mutableSetOf<List<Int>>()
        val queue = ArrayDeque<Pair<List<Int>, Long>>()
        queue.add(Pair(robots, 0L))
        while (queue.size > 0) {
            val (r, d) = queue.removeFirst()
            println("Visit $r $d ${queue.size}")
            if (r in visited) continue
            visited.add(r)
            for (dir in directions) {
                val reg = calculatePositions(region, r, dir)
                if (reg == shelters) return d + 1
                if (reg in visited) continue
                queue.add(Pair(reg, d + 1))
            }
        }
        return Long.MAX_VALUE
    }

    fun part1(input: List<List<String>>): Long {
        var result = 1L
        for (region in input) {
            var regionResult = 0L
            for (c in region[1].indices) {
                if (region[1][c] == '@') {
                    regionResult += bfs(region, 1, c, 'S')
                }
            }
            result *= regionResult
        }
        return result
    }

    fun part2(input: List<List<String>>): Long {
        var result = 1L
        for (region in input) {
            var regionResult = 0L
            val robots = region[1].indices.filter { region[1][it] == '@' }.map { encode(1, it) }
            val shelters = region[region.size - 2].indices.filter { region[region.size - 2][it] == 'S' }.map { encode(region.size - 2, it) }
            result *= bfs2(region, robots, shelters)
        }
        return result
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("10_test")
    check(part1(testInput) == 48384L)
    check(part2(testInput) == 21L * 16L * 34L)

    val input = readInput("10")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
