import java.io.File

class Day7 {

    data class Coors(val row: Int, val col: Int) {
        operator fun plus(other: Coors): Coors {
            return Coors(row + other.row, col + other.col)
        }
    }

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val map = readFileAsList("input.txt")
        var start = Coors(0, 0)
        val beams = mutableListOf<Coors>()
        map.indices.forEach { rowIndex ->
            map[rowIndex].indices.forEach { colIndex ->
                if (map[rowIndex][colIndex] == 'S') {
                    start = Coors(rowIndex, colIndex)
                } else if (map[rowIndex][colIndex] == '^') {
                    beams.add(Coors(rowIndex, colIndex))
                }
            }
        }
        var firstStar = 0
        var secondStar = 0L
        var manifolds = mutableMapOf<Coors, Long>(start to 1)
        while (manifolds.isNotEmpty()) {
            val newManifolds = mutableMapOf<Coors, Long>()
            if (manifolds.values.sum() > secondStar) {
                secondStar = manifolds.values.sum()
            }
            manifolds.forEach { position, count ->
                val newPosition = position + Coors(1, 0)
                if (newPosition in beams) {
                    firstStar ++
                    newManifolds.merge(newPosition + Coors(0, 1), count) { old, new -> old + new }
                    newManifolds.merge(newPosition + Coors(0, -1), count) { old, new -> old + new }
                } else if (newPosition.row < map.size){
                    newManifolds.merge(newPosition, count) { old, new -> old + new }
                }
            }
            manifolds = newManifolds
        }
        println(firstStar)
        println(secondStar)
    }
}