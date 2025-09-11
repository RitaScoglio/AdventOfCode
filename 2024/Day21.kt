import java.io.File

class Day21 {

    enum class Direction(val symbol: String) {
        UP("^"), DOWN("v"), LEFT("<"), RIGHT(">");
    }

    data class Coors(val x: Int, val y: Int) {
        fun move(direction: Direction): Coors {
            return when (direction) {
                Direction.UP -> Coors(x, y + 1)
                Direction.DOWN -> Coors(x, y - 1)
                Direction.LEFT -> Coors(x - 1, y)
                Direction.RIGHT -> Coors(x + 1, y)
            }
        }
    }

    private val numericalKeypad = mapOf(
        '0' to Coors(1, 0),
        'A' to Coors(2, 0),
        '1' to Coors(0, 1),
        '2' to Coors(1, 1),
        '3' to Coors(2, 1),
        '4' to Coors(0, 2),
        '5' to Coors(1, 2),
        '6' to Coors(2, 2),
        '7' to Coors(0, 3),
        '8' to Coors(1, 3),
        '9' to Coors(2, 3)
    )

    private val directionalKeypad = mapOf(
        '<' to Coors(0, 0),
        'v' to Coors(1, 0),
        '>' to Coors(2, 0),
        '^' to Coors(1, 1),
        'A' to Coors(2, 1)
    )

    val directionalShortestPaths = getShortestPaths(directionalKeypad)

    fun main() {
        val lines: List<String> = File("input.txt").readLines()
        //first star
        println(lines.sumOf { line ->
            line.findCost(3, getShortestPaths(numericalKeypad)) * line.filter { it.isDigit() }.toInt()
        })
        //second star
        println(lines.sumOf { line ->
            line.findCost(26, getShortestPaths(numericalKeypad)) * line.filter { it.isDigit() }.toInt()
        })
    }

    private fun String.findCost(
        levels: Int,
        keypad: Map<Pair<Char, Char>, List<String>>,
        cache: MutableMap<Pair<String, Int>, Long> = mutableMapOf()
    ): Long =
        cache.getOrPut(this to levels) {
            when (levels) {
                0 -> length.toLong()
                else -> {
                    "A$this".zipWithNext().sumOf {
                        (keypad[it] ?: listOf("")).minOf { path ->
                            "${path}A".findCost(levels - 1, directionalShortestPaths, cache)
                        }
                    }
                }
            }
        }

    private fun getShortestPaths(keypad: Map<Char, Coors>): Map<Pair<Char, Char>, List<String>> {
        val pairs = keypad.keys.flatMap { key1 -> keypad.keys.filter { it != key1 }.map { key2 -> key1 to key2 } }
        return pairs.associate { (a, b) -> (a to b) to shortestPath(a, b, keypad) }
    }

    private fun shortestPath(a: Char, b: Char, keypad: Map<Char, Coors>): List<String> {
        val start = keypad[a] ?: error("Key '$a' not found in keypad")
        val end = keypad[b] ?: error("Key '$b' not found in keypad")
        val paths = mutableListOf<String>()
        val queue = mutableListOf<Pair<Coors, String>>()
        val visited = mutableSetOf<Coors>()
        queue.add(Pair(start, ""))

        while (queue.isNotEmpty()) {
            val (current, path) = queue.removeAt(0)
            if (current == end) {
                paths.add(path)
            }
            visited.add(current)

            for (direction in Direction.entries) {
                val next = current.move(direction)
                if (next in keypad.values && next !in visited) {
                    queue.add(Pair(next, path + direction.symbol))
                }
            }
        }
        return paths.minOf { it.length }.let { paths.filter { path -> path.length == it } }
    }
}


