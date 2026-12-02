import java.io.File

class Day02 {

    private val waypoints = "roygbv"

    fun readFileAsString(fileName: String): String = File(fileName).readText(Charsets.UTF_8)

    fun main() {
        val program = readFileAsString("input.txt")
        val distances = calculateDistances()
        println(firstStar(("r$program").windowed(2), distances))
        println(secondStar(program, distances))
    }

    private fun firstStar(program: List<String>, distances: Map<String, Int>) = program.sumOf { distances.getValue(it) }

    private fun secondStar(program: String, distances: Map<String, Int>): Long {
        val remaining = program.groupingBy { it }.eachCount().toMutableMap()
        var totalDistance = 0L
        var current = 'r'
        while (remaining.isNotEmpty()) {
            val next = remaining.keys.maxBy { distances.getValue(current + it.toString()) }
            totalDistance += distances.getValue(current + next.toString())
            current = next
            if (remaining[current] == 1)
                remaining.remove(current)
            else
                remaining[current] = remaining.getValue(current) - 1

        }
        return totalDistance
    }

    private fun calculateDistances(): Map<String, Int> {
        val mapOfDistances = mutableMapOf<String, Int>()
        waypoints.forEach { point1 ->
            waypoints.forEach { point2 ->
                val start = waypoints.indexOf(point1)
                val end = waypoints.indexOf(point2)
                val steps = (end - start + waypoints.length) % waypoints.length
                mapOfDistances[point1 + point2.toString()] = if (steps == 0) waypoints.length else steps
            }
        }
        return mapOfDistances
    }

}