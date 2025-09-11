import java.io.File

class Day23 {

    fun main() {
        val initialGroups  = mutableMapOf<String, MutableSet<String>>()
        val seen = mutableSetOf<Set<String>>()
        File("input.txt")
            .readLines()
            .forEach { line ->
                val (a, b) = line.split("-")
                seen.add(setOf(a, b))
                initialGroups .computeIfAbsent(a) { mutableSetOf() }.add(b)
                initialGroups .computeIfAbsent(b) { mutableSetOf() }.add(a)
            }
        println(firstStar(initialGroups , seen))
        println(secondStar(initialGroups , seen))
    }

    private fun firstStar(connections: Map<String, Set<String>>, initialGroups: Set<Set<String>>): Int {
        var triplesCounter = 0
        val seen = initialGroups.toMutableSet()
        val queue = ArrayDeque(seen)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            if (current.size == 3 && current.any { it.startsWith("t") }) {
                triplesCounter++
            }
            expandGroup(current, connections, seen, queue)
        }
        return triplesCounter
    }

    private fun secondStar(connections: Map<String, Set<String>>, initialGroups: Set<Set<String>>): String {
        var maxGroup = emptySet<String>()
        val seen = initialGroups.toMutableSet()
        val queue = ArrayDeque(initialGroups)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            if (current.size > maxGroup.size) {
                maxGroup = current
            }
            expandGroup(current, connections, seen, queue)
        }
        return maxGroup.sorted().joinToString(",")
    }

    private fun expandGroup(current: Set<String>, connections: Map<String, Set<String>>, seen: MutableSet<Set<String>>, queue: ArrayDeque<Set<String>>) {
        val neighbours = current.map { connections[it].orEmpty() }
            .reduceOrNull { acc, set -> acc.intersect(set) }?.toList() ?: emptyList()
        for (neighbour in neighbours) {
            val newGroup = current + neighbour
            if (seen.add(newGroup)) {
                queue.add(newGroup)
            }
        }
    }
}

