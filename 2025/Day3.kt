import java.io.File

class Day3 {

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        var joltageFirst = 0L
        var joltageSecond = 0L
        readFileAsList("input.txt").forEach { bank ->
            joltageFirst += getMaxJoltage(bank, 2)
            joltageSecond += getMaxJoltage(bank, 12)
        }
        println(joltageFirst)
        println(joltageSecond)
    }

    fun getMaxJoltage(bank: String, numOfBatteries: Int): Long {
        var startIndex = 0
        var joltage = ""
        (1..numOfBatteries).forEach { battery ->
            val indexedBank = bank.withIndex().toList()
            val (index, jolt) = indexedBank.slice(startIndex until  bank.length - numOfBatteries + battery).maxBy { it.value }
            joltage += jolt
            startIndex = index + 1
        }
        return joltage.toLong()
    }
}

