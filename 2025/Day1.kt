import java.io.File

class Day1 {

    data class Ring(var position: Int, var max: Int) {
        var firstStarCounter = 0
        var secondStarCounter = 0

        fun rotate(direction: Int, steps: Int) {
            repeat(steps) {
                position = (position + direction).mod(max)
                if (position == 0)
                    secondStarCounter++
            }
            if (position == 0)
                firstStarCounter++
        }
    }

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val rotations =
            readFileAsList("input.txt").map { rotation -> Pair(rotation.first(), rotation.substring(1).toInt()) }
        val ring = Ring(50, 100)
        rotations.forEach { rotation -> ring.rotate(if (rotation.first == 'R') 1 else -1, rotation.second) }
        println(ring.firstStarCounter)
        println(ring.secondStarCounter)
    }
}