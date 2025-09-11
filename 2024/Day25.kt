import java.io.File

class Day25 {

    data class PinHeights(val first: Int, val second: Int, val third: Int, val fourth: Int, val fifth: Int) {
        fun plus(other: PinHeights): PinHeights {
            return PinHeights(this.first+other.first, this.second+other.second, this.third+other.third, this.fourth+other.fourth, this.fifth+other.fifth)
        }

        fun lessOrEqual(other: PinHeights): Boolean {
            return this.first <= other.first &&
                   this.second <= other.second &&
                   this.third <= other.third &&
                   this.fourth <= other.fourth &&
                   this.fifth <= other.fifth
        }
    }

    fun main() {
        val keys = mutableListOf<PinHeights>()
        val locks = mutableListOf<PinHeights>()
        File("input.txt").readText().split("\r\n\r\n").forEach { schematic ->
            schematic.split("\r\n").let {
                val heights: List<Int> = (0 until it.first().length).map { col ->
                    it.count { row -> row[col] == '#' }
                }
                if (it.first().all() { char -> char == '#' })
                    locks.add(PinHeights(heights[0], heights[1], heights[2], heights[3], heights[4]))
                else
                    keys.add(PinHeights(heights[0], heights[1], heights[2], heights[3], heights[4]))
            }
        }
        println(locks.sumOf { lock -> keys.count { (it.plus(lock)).lessOrEqual(PinHeights(7, 7, 7, 7, 7)) }})
    }
}