import java.io.File
import kotlin.math.abs


class Day03 {

    data class Tree(val row: Double, val col: Double) {

        fun diagonal(other: Tree): Boolean {
            val rowDistance = abs(row - other.row)
            val colDistance = abs(col - other.col)
            return rowDistance != 0.0 && colDistance != 0.0 && rowDistance == colDistance
        }

        fun midpoint(other: Tree): Tree = Tree((row + other.row) / 2, (col + other.col) / 2)

        fun perpendicularHalf(other: Tree): Tree = Tree((row - other.row) / 2, (col - other.col) / 2)
    }

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val input = readFileAsList("input.txt")
        val forestMap = mutableListOf<Tree>()
        input.indices.forEach { row ->
            input[row].indices.forEach { col ->
                if (input[row][col] == '#') forestMap.add(
                    Tree(row.toDouble(), col.toDouble())
                )
            }
        }
        println(firstStar(forestMap))
        println(secondStar(forestMap))
    }

    private fun firstStar(forestMap: List<Tree>) =
        forestMap.indices.sumOf { t1 ->
            (t1 + 1 until forestMap.size).count { t2 ->
                val tree3 = Tree(forestMap[t1].row, forestMap[t2].col)
                val tree4 = Tree(forestMap[t2].row, forestMap[t1].col)
                forestMap[t1].diagonal(forestMap[t2]) && tree3 in forestMap && tree4 in forestMap
            }
        } / 2

    private fun secondStar(forestMap: List<Tree>) =
        forestMap.indices.sumOf { t1 ->
            (t1 + 1 until forestMap.size).count { t2 ->
                val midpoint = forestMap[t1].midpoint(forestMap[t2])
                val perpendicularHalf = forestMap[t1].perpendicularHalf(forestMap[t2])
                val tree3 = Tree(midpoint.row - perpendicularHalf.col, midpoint.col + perpendicularHalf.row)
                val tree4 = Tree(midpoint.row + perpendicularHalf.col, midpoint.col - perpendicularHalf.row)
                tree3 in forestMap && tree4 in forestMap
            }
        } / 2
}