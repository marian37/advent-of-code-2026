import java.io.File

fun main() {
    fun readInput(name: String) = File("$name.txt").readLines()

    fun preparseLines(input: List<String>): MutableList<Pair<String, Pair<Pair<Int, Int>?, String?>>> {
        val result = mutableListOf<Pair<String, Pair<Pair<Int, Int>?, String?>>>()
        for (line in input) {
            val parts = line.split(" is ")
            val parsed = when (parts[1][0]) {
                'a' -> {
                    val p = parts[1].slice(3..<parts[1].length).split(",")
                    Pair(Pair(Integer.parseInt(p[0]), Integer.parseInt(p[1])), null)
                }
                'b' -> {
                    val p = parts[1].split(" ")
                    Pair(null, "${p[p.size-3]},${p[p.size-1]}")
                }
                else -> {
                    val p = parts[1].split(" ").first()
                    val pp = p.split(",")
                    Pair(Pair(Integer.parseInt(pp[0]), Integer.parseInt(pp[1])), parts[1].split(" ").last())
                }
            }
            result.add(Pair(parts[0], parsed))
        }
        return result
    }

    fun processInput(input: List<String>): MutableMap<String, MutableList<Pair<Pair<Int, Int>?, String?>>> {
        val locations = mutableMapOf<String, MutableList<Pair<Pair<Int, Int>?, String?>>>()
        for (line in input) {
            val parts = line.split(" is ")
            val parsed = when (parts[1][0]) {
                'a' -> {
                    val p = parts[1].slice(3..<parts[1].length).split(",")
                    Pair(Pair(Integer.parseInt(p[0]), Integer.parseInt(p[1])), null)
                }
                'b' -> {
                    val p = parts[1].split(" ")
                    Pair(null, "${p[p.size-3]},${p[p.size-1]}")
                }
                else -> {
                    val p = parts[1].split(" ").first()
                    val pp = p.split(",")
                    Pair(Pair(Integer.parseInt(pp[0]), Integer.parseInt(pp[1])), parts[1].split(" ").last())
                }
            }
            if (parts[0] in locations) {
                locations[parts[0]]?.add(parsed)
            } else {
                locations.put(parts[0], mutableListOf(parsed))
            }
        }
        return locations
    }

    fun middle(a: Pair<Int, Int>, b: Pair<Int, Int>): Pair<Int, Int> {
        return Pair((a.first + b.first)/2, (a.second+b.second)/2)
    }

    fun move(n: Pair<Int, Int>, offset: Pair<Int, Int>): Pair<Int, Int> {
        return Pair(n.first+offset.first, n.second+offset.second)
    }

    fun solve(locations: MutableMap<String, MutableList<Pair<Pair<Int, Int>?, String?>>>, current: String, visited: Set<String>): Pair<Int, Int> {
        // println(visited)
        val currentLocList = locations[current]
        if (currentLocList != null) {
            if (currentLocList.size == 1) {
                val currentLoc = currentLocList.first()
                if (currentLoc.first != null && currentLoc.second == null) return currentLoc.first!!
                if (currentLoc.first == null) {
                    val p = currentLoc.second?.split(",") ?: listOf("", "")
                    val a = solve(locations, p[0], visited + p[0])
                    val b = solve(locations, p[1], visited + p[1])
                    val c = middle(a, b)
                    locations[current] = mutableListOf(Pair(c, null))
                    // println("C: $c $current")
                    return c
                }
                val n = solve(locations, currentLoc.second ?: "", visited + currentLoc.second!!)
                val m = move(n, currentLoc.first!!)
                locations[current] = mutableListOf(Pair(m, null))
                // println("M: $m $current")
                return m
            }
            // println("Multiple options $current $currentLocList")
            // for (currentLoc in currentLocList) {
            //     if (visited.contains(currentLoc.second)) continue
            //     if (currentLoc.first != null && currentLoc.second == null) return currentLoc.first!!
            //     if (currentLoc.first == null) {
            //         val p = currentLoc.second?.split(",") ?: listOf("", "")
            //         val a = solve(locations, p[0], visited + p[0])
            //         val b = solve(locations, p[1], visited + p[1])
            //         val c = middle(a, b)
            //         locations[current] = mutableListOf(Pair(c, null))
            //         // println("C: $c $current")
            //         return c
            //     }
            //     val n = solve(locations, currentLoc.second ?: "", visited + currentLoc.second!!)
            //     val m = move(n, currentLoc.first!!)
            //     locations[current] = mutableListOf(Pair(m, null))
            //     // println("M: $m $current")
            //     return m
            // }
        }
        println("Something went wrong: $current")
        // for ((l, dl) in locations) {
        //     if (visited.contains(l)) continue
        //     for (d in dl) {
        //         if (d.second == current) {
        //             println("$l $dl")
        //             val a = solve(locations, l, visited+l)
        //             val curr = move(a, Pair(-d.first?.first!!, -d.first?.second!!))
        //             locations[current] = mutableListOf(Pair(curr, null))
        //             return curr
        //         }
        //     }
        // }
        // println("Still having problem")
        return Pair(0, 0)
    }

    fun part1(input: List<String>): Pair<Int, Int> {
        val locations = processInput(input)
        return solve(locations, "SHOVEL", setOf("SHOVEL"))
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("07_test")
    check(part1(testInput) == Pair(10185,13797))

    val input = readInput("07")
    println(part1(input))
}

// command:
// kotlinc -include-runtime -d template.jar template.kt
// java -jar template.jar
