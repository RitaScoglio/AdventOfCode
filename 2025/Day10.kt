import com.microsoft.z3.*
import java.io.File

class Day10 {

    data class Machine(val lights: List<Int>, val buttons: List<List<Int>>, val joltage: List<Int>)

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val machines = readFileAsList("input.txt").map { line ->
            val parts = line.split(" ")
            val indicator = "#".toRegex()
            val lights = indicator.findAll(parts[0]).flatMap { it.range.toList() }.map { it - 1 }.toList()
            val buttons = (1 until parts.size - 1).map { part ->
                parts[part].drop(1).dropLast(1).split(",").map { it.toInt() }
            }
            val joltage = parts[parts.size - 1].dropLast(1).drop(1).split(",").map { it.toInt() }
            Machine(lights, buttons, joltage)
        }
        println(firstStar(machines))
        println(secondStar(machines))
    }

    fun firstStar(machines: List<Machine>): Int {
        var sum = 0
        machines.forEach { machine ->
            val used = mutableSetOf<List<Int>>()
            val queue = mutableListOf<Pair<List<Int>, Int>>()
            machine.buttons.forEach { button ->
                queue.add(Pair(button, 1))
                used.add(button)
            }
            while (true) {
                val (current, counter) = queue.removeFirst()
                if (current == machine.lights) {
                    sum += counter
                    break
                }
                machine.buttons.forEach { button ->
                    val next = current.toMutableList()
                    button.forEach { light ->
                        if (light in current) {
                            next.remove(light)
                        } else
                            next.add(light)
                        next.sort()
                    }
                    if (!used.contains(next)) {
                        queue.add(Pair(next, counter + 1))
                        used.add(next)
                    }
                }
            }
        }
        return sum
    }

    fun secondStar(machines: List<Machine>): Long {
        var sum = 0L
        machines.forEach { machine ->
            val context = Context()
            val optimization = context.mkOptimize()
            val buttonVariables: List<IntExpr> = machine.buttons.indices.map { i -> context.mkIntConst("c_$i") }

            buttonVariables.forEach { optimization.Assert(context.mkGe(it, context.mkInt(0))) }


            machine.joltage.forEachIndexed { pos, jol ->
                val affects = buttonVariables.filterIndexed { idx, _ -> pos in machine.buttons[idx] }
                val sum = if (affects.isEmpty()) context.mkInt(0) else context.mkAdd(*affects.toTypedArray())
                optimization.Add(context.mkEq(sum, context.mkInt(jol)))
            }

            val total = context.mkAdd(*buttonVariables.toTypedArray())
            optimization.MkMinimize(total)

            if (optimization.Check() == Status.SATISFIABLE) {
                val model = optimization.model
                sum += buttonVariables.sumOf { (model.evaluate(it, true)).toString().toLong() }

            }
        }
        return sum
    }
}