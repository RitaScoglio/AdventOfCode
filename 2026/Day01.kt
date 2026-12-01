import java.io.File

class Day01 {

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val frequencies = readFileAsList("input.txt").groupingBy { it }.eachCount().entries.sortedBy { it.value }
        println(product(frequencies.takeLast(3)))
        println(product(frequencies.reversed().takeLast(3)))
    }

    private fun product(entries: List<Map.Entry<String, Int>>): Int =
        entries.fold(1) { result, entry -> result * entry.key.toInt() }
}
