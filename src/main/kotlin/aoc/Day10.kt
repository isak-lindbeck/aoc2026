package aoc

import aoc.utils.CharMatrix
import aoc.utils.Dir
import aoc.utils.Point
import java.util.PriorityQueue
import kotlin.Char
import kotlin.Int
import kotlin.Pair
import kotlin.String
import kotlin.collections.ArrayDeque
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableMap
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.filter
import kotlin.collections.getValue
import kotlin.collections.isNotEmpty
import kotlin.collections.listOf
import kotlin.collections.map
import kotlin.collections.maxOf
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.set
import kotlin.collections.sortBy
import kotlin.collections.toMutableMap
import kotlin.collections.toSet
import kotlin.sequences.filter
import kotlin.sequences.map
import kotlin.to


class Day10 : Day() {

    val edges = listOf(
        Dir.UP,
        Dir.RIGHT,
        Dir.DOWN,
        Dir.LEFT,
    )

    override fun solve(input: String): Pair<String, String> {

        val matrices = input.split("\n\n")
            .map { s -> CharMatrix(s, '#') }
            .toSet()

        var ans1 = 1L
        var ans2 = 1L
        for (matrix in matrices) {
            val distances = djikstra(matrix)
            ans1 *= matrix.asSequence()
                .filter { (_, char) -> char == '@' }
                .sumOf { (point, _) -> distances[point]!! }

            ans2 *= aStar(matrix, costs = distances)
        }

        return Pair(
            ans1.toString(),
            ans2.toString(),
        )
    }

    fun djikstra(matrix: CharMatrix): MutableMap<Point, Int> {
        val queue = ArrayDeque<Point>()
        val dist = mutableMapOf<Point, Int>()
        val prev = mutableMapOf<Point, Point>()

        for ((point, char) in matrix) {
            if (char == '#') continue
            dist[point] = Int.MAX_VALUE - 10_000
            queue.add(point)
        }

        matrix.asSequence()
            .filter { (_, char) -> char == 'S' }
            .forEach { (point, _) ->
                queue.add(point)
                dist[point] = 0
            }

        while (queue.isNotEmpty()) {
            queue.sortBy { point -> dist[point] }
            val current = queue.removeFirst()

            for (dir in edges) {
                val next = current + dir
                val ch = matrix[next]
                if (ch == '#') continue
                val alt = dist.getValue(current) + 1
                if (alt < dist.getValue(next)) {
                    dist[next] = alt
                    prev[next] = current
                }
            }
        }

        val distFiltered = dist.filter { (_, value) -> value >= 0 }.toMutableMap()
        return distFiltered
    }

    fun CharMatrix.getPointsAtChar(ch: Char): List<Point> {
        return this.asSequence()
            .filter { (_, char) -> char == ch }
            .map { (point, _) -> point }
            .sortedBy { point -> (point.x * 10000) + point.y }
            .toList()
    }
    
    fun aStar(matrix: CharMatrix, costs: Map<Point, Int>): Int {
        fun hueristic(points: List<Point>): Int = points.maxOf(costs::getValue)
        
        val fScore = mutableMapOf<List<Point>, Int>()
        val steps = mutableMapOf<List<Point>, Int>()

        val goal = matrix.getPointsAtChar('S')
        val start = matrix.getPointsAtChar('@')
        fScore[start] = 0
        steps[start] = 0

        val queue = PriorityQueue<Pair<List<Point>, Int>>(compareBy { key -> fScore.getValue(key.first) })
        queue.add(start to 0)

        while (queue.isNotEmpty()) {
            val (current, stepCount) = queue.poll()

            if (current == goal) return stepCount

            for (dir in edges) {
                val next = mutableListOf<Point>()
                for (point in current) {
                    val neighbour = point + dir
                    if (matrix[neighbour] == '#') {
                        next.add(point)
                    } else {
                        next.add(neighbour)
                    }
                }
                if (current == next) continue

                val nextStepCount = stepCount + 1
                val alt = steps.getOrDefault(next, Int.MAX_VALUE)
                if (nextStepCount < alt) {
                    steps[next] = nextStepCount
                    fScore[next] = nextStepCount + hueristic(next)
                    queue.add(next to nextStepCount)
                }
            }
        }
        throw UnknownError("Failed to find goal")
    }
}