import java.io.File

class Day12 {

    data class Board(val area: Int, val numberOfTiles: List<Int>)

    fun readFile(fileName: String): String = File(fileName).readText(Charsets.UTF_8)

    fun main() {
        val input = readFile("input.txt").split("\r\n\r\n")
        val tileSizes = input.take(6).map { tile -> tile.count { it == '#' } }
        val boards = input.last().lines().map { line ->
            line.split(": ").let { (size, pieces) ->
                Board(size.split("x").map { it.toInt() }.reduce { acc, i -> acc * i }, pieces.split(" ").map { it.toInt() }) }
        }
        val possibleBoards = boards.count { board ->
            val totalOccupied = board.numberOfTiles.indices.sumOf { tile -> tileSizes[tile] * board.numberOfTiles[tile] }
            totalOccupied <= board.area
        }
        println(possibleBoards)
    }
}