import java.awt.geom.Area
import java.awt.geom.Path2D
import java.io.File
import kotlin.math.abs

class Day9 {

    data class Tile(val row: Double, val col: Double)

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val tiles = readFileAsList("input.txt").map { it.split(",") }.map { Tile(it[0].toDouble(), it[1].toDouble()) }
        println(firstStar(tiles))
        println(secondStar(tiles))
    }

    fun firstStar(tiles: List<Tile>): Long = tiles.indices.flatMap { i ->
            (i+1 until tiles.size).map { j ->
                (abs(tiles[i].row - tiles[j].row)+1) * (abs(tiles[i].col - tiles[j].col)+1)
            }
        }.max().toLong()

    fun secondStar(tiles: List<Tile>): Long {
        val polygon = Area(Path2D.Double().apply {
            moveTo(tiles[0].row, tiles[0].col)
            tiles.drop(1).forEach { lineTo(it.row, it.col) }
            closePath()
        })

        return tiles.indices.flatMap { i ->
            (i + 1 until tiles.size).map { j ->
                val rectangle = Area(Path2D.Double().apply {
                    moveTo(tiles[i].row, tiles[i].col)
                    lineTo(tiles[i].row, tiles[j].col)
                    lineTo(tiles[j].row, tiles[j].col)
                    lineTo(tiles[j].row, tiles[i].col)
                })
                rectangle.subtract(polygon)
                if (rectangle.isEmpty) (abs(tiles[i].row - tiles[j].row) + 1) * (abs(tiles[i].col - tiles[j].col) + 1) else 0.toDouble()
            }
        }.max().toLong()
    }

}