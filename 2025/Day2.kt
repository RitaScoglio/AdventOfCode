import java.io.File

class Day2 {

    fun readFile(fileName: String): String = File(fileName).readText(Charsets.UTF_8)

    fun main() {
        val invalidIDs1 = mutableListOf<Long>()
        val invalidIDs2 = mutableListOf<Long>()
        readFile("input.txt").split(",").map { it.split("-") }
            .map { pair ->
            (pair[0].toLong()..pair[1].toLong()).forEach { id ->
                val strId = id.toString()
                if (strId.substring(0, strId.length / 2) == strId.substring(strId.length / 2)) {
                    invalidIDs1.add(id)
                }
                for (size in 1 until strId.length) {
                    if (strId.windowed(size, size, true).distinct().size == 1){
                        invalidIDs2.add(id)
                        break
                    }
                }
            }
        }
        println(invalidIDs1.sum())
        println(invalidIDs2.sum())
    }
}