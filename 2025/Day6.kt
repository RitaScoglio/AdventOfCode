import java.io.File

class Day6 {
    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val lines = readFileAsList("input.txt")
        println(firstStart(lines))
        println(secondStar(lines))
    }

    fun firstStart(lines: List<String>): Long =
        lines.map { it.trim().split(Regex("\\s+")) }.let {
            it.first().indices.sumOf { col ->
                val values = it.dropLast(1).map { it[col].toLong() }
                if (it.last()[col] == "*")
                    values.fold(1L, Long::times)
                else
                    values.sum()
            }
        }

    fun secondStar(lines: List<String>): Long =
        lines.maxOf { it.length }.let { maxLen ->
            generateSequence(0 to 0) { (i, _) ->
                if (i >= maxLen) null else {
                    val next =
                        lines.last().indexOfAny(charArrayOf('*', '+'), i + 1).let { if (it == -1) maxLen else it }
                    next to i
                }
            }.drop(1).map { (next, i) ->
                val numbers = (i until next)
                    .map { col ->
                        lines.dropLast(1)
                            .map { it.getOrNull(col) ?: ' ' }
                            .joinToString("")
                            .trim()
                    }
                    .filter { it.isNotEmpty() }
                    .map(String::toLong)
                if (lines.last()[i] == '*')
                    numbers.fold(1L, Long::times)
                else
                    numbers.sum()
            }.sum()
        }
}