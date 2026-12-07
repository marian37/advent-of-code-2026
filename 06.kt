import java.io.File
import kotlin.math.abs

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun bfs3(
        graph: Map<Int, Set<Int>>,
        start: Int,
        expected: List<Int>,
    ): Pair<Int, Int> {
        if (start in expected) return Pair(start, 0)
        val unvisited = graph.keys.toMutableSet()
        val q = ArrayDeque<Pair<Int, Int>>()
        q.add(Pair(start, 0))
        unvisited.remove(start)
        while (q.size > 0) {
            val (current, d) = q.removeFirst()
            val neighbours = graph[current] ?: listOf<Int>()
            for (n in neighbours) {
                if (n in expected) return Pair(n, d + 1)
                if (n in unvisited) {
                    q.add(Pair(n, d + 1))
                    unvisited.remove(n)
                }
            }
        }
        return Pair(-1, -1)
    }

    fun bfs2(
        graph: Map<Int, Set<Int>>,
        start: Int,
        expected: Int,
    ): Int {
        val unvisited = graph.keys.toMutableSet()
        val q = ArrayDeque<Pair<Int, Int>>()
        q.add(Pair(start, 0))
        unvisited.remove(start)
        while (q.size > 0) {
            val (current, d) = q.removeFirst()
            val neighbours = graph[current] ?: listOf<Int>()
            for (n in neighbours) {
                if (n == expected) return d + 1
                if (n in unvisited) {
                    q.add(Pair(n, d + 1))
                    unvisited.remove(n)
                }
            }
        }
        return -1
    }

    fun bfs(graph: Map<Int, Set<Int>>): Int {
        val unvisited = graph.keys.toMutableSet()
        val q = ArrayDeque<Int>()
        val corners = graph.keys.groupBy { graph[it]?.size ?: 0 }[2] ?: listOf<Int>()
        for (c in corners) {
            q.add(c)
            unvisited.remove(c)
        }
        var last = -1
        while (q.size > 0) {
            val current = q.removeFirst()
            val neighbours = graph[current] ?: listOf<Int>()
            for (n in neighbours) {
                if (n in unvisited) {
                    last = n
                    q.add(n)
                    unvisited.remove(n)
                }
            }
        }
        return last
    }

    fun parseInput(input: List<String>): Map<Int, Set<Int>> {
        val g = mutableMapOf<Int, MutableSet<Int>>()
        for (line in input) {
            val s = line.split("-")
            val si = Integer.parseInt(s[0])
            val sn = s[1].split(",").map { Integer.parseInt(it) }
            if (si in g) {
                g[si]?.addAll(sn)
            } else {
                g.put(si, sn.toMutableSet())
            }
            for (n in sn) {
                g[n]?.add(si) ?: g.put(n, mutableSetOf(si))
            }
        }
        return g
    }

    fun distance(
        p1: Pair<Int, Int>,
        p2: Pair<Int, Int>,
    ): Int = abs(p1.first - p2.first) + abs(p1.second - p2.second)

    fun part1(input: List<String>): Int {
        val graph = parseInput(input)
        return bfs(graph)
    }

    fun getCoordinates(
        coordinates: List<Pair<Int, Int>>,
        distances: List<Int>,
    ): Pair<Int, Int> {
        for (k in 0..distances[0]) {
            val l = distances[0] - k
            val points =
                listOf(
                    Pair(coordinates[0].first + k, coordinates[0].second + l),
                    Pair(coordinates[0].first + k, coordinates[0].second - l),
                    Pair(coordinates[0].first - k, coordinates[0].second + l),
                    Pair(coordinates[0].first - k, coordinates[0].second - l),
                )
            for (p in points) {
                if (coordinates.indices.all { distance(p, coordinates[it]) == distances[it] }) {
                    return p
                }
            }
        }
        return Pair(-1, -1)
    }

    fun part2(
        input: List<String>,
        test: Boolean = false,
    ): Pair<Int, Int> {
        val graph = parseInput(input)
        val corners = graph.keys.groupBy { graph[it]?.size ?: 0 }[2] ?: listOf<Int>()
        val edge = graph.keys.groupBy { graph[it]?.size ?: 0 }[3] ?: listOf<Int>()
        val coordinates =
            if (test) {
                listOf(Pair(11, 20), Pair(10, 22), Pair(12, 20))
            } else {
                listOf(Pair(20, 26), Pair(20, 66), Pair(60, 26)) // listOf(Pair(47, 30), Pair(29, 59), Pair(56, 35))
            }
        val expected = if (test) 7 else 2026
        val distances = mutableListOf<Int>()
        for (i in 1..3) {
            distances.add(bfs2(graph, i, expected))
            val (se, sed) = bfs3(graph, i, edge)
            println("SE $se $sed")
            val (sc, scd) = bfs3(graph, i, corners)
            val (sc2, scd2) = bfs3(graph, i, corners.filter { it != sc })
            println("SC $sc $scd $sc2 $scd2")
        }

        if (!test) {
            val finalCorners = listOf(1499, 1491, 51)
            distances.clear()
            for (i in 0..2) {
                distances.add(bfs2(graph, finalCorners[i], expected))
            }
        }

        return getCoordinates(coordinates, distances)
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("06_test")
    check(part1(testInput) == 6)
    check(part2(testInput, true) == Pair(12, 22))

    val input = readInput("06")
    println(part1(input))
    println(part2(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
