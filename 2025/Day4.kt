import java.io.File
import kotlin.collections.set

class Day4 {

    data class Coors(val row: Int, val col: Int) {
        operator fun plus(other: Coors): Coors {
            return Coors(this.row + other.row, this.col + other.col)
        }
    }

    enum class Neighbor(val coors: Coors) {
        UP(Coors(0, -1)),
        DOWN(Coors(0, 1)),
        LEFT(Coors(-1, 0)),
        RIGHT(Coors(1, 0)),
        UP_LEFT(Coors(-1, -1)),
        UP_RIGHT(Coors(1, -1)),
        DOWN_LEFT(Coors(-1, 1)),
        DOWN_RIGHT(Coors(1, 1))
    }

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val map = mutableMapOf<Coors, Char>()
        readFileAsList("input.txt").forEachIndexed { indexRow, row ->
            row.forEachIndexed { indexCol, char ->
                map.put(Coors(indexRow, indexCol), char)
            }
        }
        println(firstStar(map))
        println(secondStar(map))

    }

    fun firstStar(map: Map<Coors, Char>): Int = map.filter { it.value == '@' }.map { (coors, _ ) ->
        if (Neighbor.entries.map { neighbor -> map.getOrElse(coors + neighbor.coors) { '.' } }.count { it == '@' } < 4)
            1 else 0 }.sum()

    fun secondStar(map: MutableMap<Coors, Char>): Int {
        var counter = 0
        do {
            val liftedPapers = mutableListOf<Coors>()
            map.filter { it.value == '@' }.forEach { coors, _  ->
                if (Neighbor.entries.map { neighbor -> map.getOrElse(coors.plus(neighbor.coors)) { '.' } }.count { it == '@' } < 4)
                    liftedPapers.add(coors) }
            liftedPapers.forEach { coors -> map[coors] = '.' }
            counter += liftedPapers.size
        } while (liftedPapers.isNotEmpty())
        return counter
    }
}