import java.io.File

class Day04 {

    fun readFileAsList(fileName: String): List<String> = File(fileName).readLines()
    fun main() {
        val barcodes = readFileAsList("input.txt")
        println(computeNumberOfInstructions(barcodes))
        println(computeNumberOfInstructions(listOf(barcodes.joinToString(""))))
    }

    private fun computeNumberOfInstructions(barcodes: List<String>): Int =
        barcodes.sumOf { barcode ->
            var chunkSize = 1
            while (chunkSize < barcode.length) {
                val chunks = barcode.chunked(chunkSize)
                if (couldBePrinted(chunks)) break
                chunkSize++
            }
            chunkSize
        }

    private fun couldBePrinted(chunks: List<String>): Boolean {
        val pattern = chunks.first().toCharArray()
        return chunks.drop(1).all { chunk ->
            chunk.indices.all { index ->
                when {
                    chunk[index] == '?' -> true
                    pattern[index] == '?' -> {
                        pattern[index] = chunk[index]
                        true
                    }
                    else -> pattern[index] == chunk[index]
                }
            }
        }
    }
}