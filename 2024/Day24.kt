import java.io.File

class Day24 {
    private data class Gate(val input1: String, val input2: String, val operation: String, val output: String)

    fun main() {
        val channels = mutableMapOf<String, Boolean>()
        val queue = mutableListOf<Gate>()
        File("input.txt")
            .readLines()
            .forEach { line ->
                if (line.contains(":"))
                    line.split(": ").let { parts ->
                        channels[parts[0]] = parts[1] == "1"
                    }
                else if (line.contains("->")) {
                    line.replace("-> ", "").split(" ")
                        .let { parts -> Gate(parts[0], parts[2], parts[1], parts[3]).let { queue.add(it) } }
                }
            }
        while (queue.isNotEmpty()) {
            val gate = queue.removeFirst()
            if (gate.input1 in channels && gate.input2 in channels) {
                val value1 = channels[gate.input1]
                val value2 = channels[gate.input2]
                when (gate.operation) {
                    "AND" -> channels[gate.output] = (value1 == true && value2 == true)
                    "OR" -> channels[gate.output] = (value1 == true || value2 == true)
                    "XOR" -> channels[gate.output] = (value1 != value2)
                }
            } else {
                queue.add(gate)
            }
        }

        //second star helper
        val binaryValueX = channelsToBinary(channels, "x")
        val binaryValueY = channelsToBinary(channels, "y")
        val binaryValueZ = channelsToBinary(channels, "z")
        val b = (binaryValueX + binaryValueY).toString(2)

        val a = binaryValueZ.toString(2)
        println(a)
        println(b)
        (0..a.length - 1).forEach { i ->
            if (a[i] != b[i]) {
                println(a.length - i - 1)
            }
        }

        //first star
        println(binaryValueX)
    }

    private fun channelsToBinary(channels: Map<String, Boolean>, type: String)  = channels.filter { (key, _) -> type in key }.entries.sortedByDescending { it.key.substringAfter(type) }
            .joinToString("") { (_, value) -> if (value) "1" else "0" }.toLong(2)
}
