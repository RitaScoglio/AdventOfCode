import java.io.File
import kotlin.math.pow
import kotlin.math.sqrt

class Day8 {

    data class Box(val x: Double, val y: Double, val z: Double) {
        fun distanceTo(other: Box): Double =
            sqrt((x - other.x).pow(2) + (y - other.y).pow(2) + (z - other.z).pow(2))
    }

    fun readFileAsList(fileName: String): List<String> = File(fileName).useLines { it.toList() }

    fun main() {
        val boxes = readFileAsList("input.txt").map { line ->
            line.split(",").let { Box(it[0].toDouble(), it[1].toDouble(), it[2].toDouble()) }
        }
        val pairsOfBoxes = buildList {
            boxes.indices.forEach { box1 ->
                (box1 + 1 until boxes.size).forEach { box2 ->
                    add(Triple(box1, box2, boxes[box1].distanceTo(boxes[box2])))
                }
            }
        }.sortedBy { it.third }
        val clusters = mutableListOf<List<Int>>()
        var counter = 0
        for ((box1, box2, _) in pairsOfBoxes) {
            val cluster1 = clusters.indexOfFirst { it.contains(box1) }
            val cluster2 = clusters.indexOfFirst { it.contains(box2) }
            when {
                cluster1 == -1 && cluster2 == -1 -> {
                    clusters.add(listOf(box1, box2))
                }
                cluster1 != -1 && cluster2 == -1 -> {
                    val clusterIndex = clusters.indexOfFirst { it.contains(box1) }
                    clusters[clusterIndex] = clusters[clusterIndex] + box2
                }
                cluster1 == -1 && cluster2 != -1 -> {
                    val clusterIndex = clusters.indexOfFirst { it.contains(box2) }
                    clusters[clusterIndex] = clusters[clusterIndex] + box1
                }
                cluster1 != cluster2 -> {
                    val mergedCluster = clusters[cluster1] + clusters[cluster2]
                    clusters.removeAt(maxOf(cluster1, cluster2))
                    clusters.removeAt(minOf(cluster1, cluster2))
                    clusters.add(mergedCluster)
                }
            }
            counter++
            if (counter == 1000)
                println("First star: ${clusters.map { it.size }.sorted().takeLast(3).reduce { acc, i -> acc * i }}")
            if (clusters.flatten().size == boxes.size && clusters.size == 1) {
                println("Second star: ${(boxes[box1].x * boxes[box2].x).toLong()}")
                break
            }
        }
    }
}