import java.io.File
import java.math.BigDecimal

class Day11 {

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val devices = readFileAsList("input.txt").map { line -> line.split(": ") }.associate { (device, out) ->
            device to out.split(" ")
        }
        println(firstStar(devices))
        println(secondStar(devices))
    }

    fun firstStar(devices: Map<String, List<String>>): Int =
        simulate(devices, mapOf("you" to 1), "out")

    fun secondStar(devices: Map<String, List<String>>): BigDecimal = listOf(simulate(devices, mapOf("svr" to 1), "fft", "out"),
            simulate(devices, mapOf("fft" to 1), "dac", "out"),
            simulate(devices, mapOf("dac" to 1), "out")).map { it.toBigDecimal() }.reduce { a, b -> a * b }

    private fun simulate(devices: Map<String, List<String>>, start: Map<String, Int>, stop: String, skip: String = ""): Int {
        var activePaths = start
        var counter = 0
        while (activePaths.isNotEmpty()) {
            val newActivePaths = mutableMapOf<String, Int>()
            activePaths.forEach { (device, count) ->
                val outputs = devices[device]!!
                when {
                    stop in outputs -> counter += count
                    skip in outputs -> {}
                    else -> outputs.forEach { outDevice ->
                        newActivePaths.merge(outDevice, count) { a, b -> a + b }
                    }
                }
            }
            activePaths = newActivePaths
        }
        return counter
    }
}