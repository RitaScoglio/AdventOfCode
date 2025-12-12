import java.io.File

class Day5 {

    fun readFile(fileName: String): String = File(fileName).readText(Charsets.UTF_8)

    fun main() {
        val inputParts = readFile("input.txt").split("\r\n\r\n")
        val ranges = inputParts[0].split("\r\n").map { line ->
            val (from, to) = line.split("-")
            (from.toLong()..to.toLong())
        }
        val ingredients = inputParts[1].split("\r\n").map { it.toLong() }
        println(firstStar(ingredients, ranges))
        println(secondStar(ranges))
    }

    fun firstStar(ingredients: List<Long>, ranges: List<LongRange>): Int = ingredients.count { ingredient ->
        ranges.any { range -> ingredient in range }
    }

    fun secondStar(ranges: List<LongRange>): Long {
        val sortedRanges = ranges.sortedBy { it.first }
        val mergedRanges = mutableListOf<LongRange>()
        for (range in sortedRanges) {
            if (mergedRanges.isEmpty() || mergedRanges.last().last < range.first - 1) {
                mergedRanges.add(range)
            } else {
                val lastRange = mergedRanges.last()
                mergedRanges[mergedRanges.size - 1] = lastRange.first..maxOf(lastRange.last, range.last)
            }
        }
        return mergedRanges.sumOf { it.last - it.first + 1 }
    }
}