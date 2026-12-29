package aoc

import aoc.utils.CharMatrix
import aoc.utils.Dir
import aoc.utils.Point
import java.util.PriorityQueue
import kotlin.collections.ArrayDeque
import kotlin.collections.sortBy


class Day10 : Day() {

    val edges = listOf(Dir.UP, Dir.RIGHT, Dir.DOWN, Dir.LEFT)

    override fun solve(input: String): Pair<String, String> {
        val matrices = input.split("\n\n")
            .map { s -> CharMatrix(s, '#') }
            .toSet()

        var ans1 = 1L
        var ans2 = 1L
        for (matrix in matrices) {
            val distances = djikstra(matrix)
            ans1 *= matrix.getPointsAtChar('@').sumOf { point -> distances.getValue(point) }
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

        matrix.filter { (_, char) -> char != '#' }
            .forEach { (point, _) ->
                dist[point] = Int.MAX_VALUE
                queue.add(point)
            }

        matrix.getPointsAtChar('S')
            .forEach { point ->
                queue.add(point)
                dist[point] = 0
            }

        while (queue.isNotEmpty()) {
            queue.sortBy { point -> dist[point] }
            val current = queue.removeFirst()

            for (dir in edges) {
                val next = current + dir
                if (matrix[next] == '#') continue
                val alt = dist.getValue(current) + 1
                if (alt < dist.getValue(next)) dist[next] = alt
            }
        }

        val distFiltered = dist.filter { (_, value) -> value >= 0 }.toMutableMap()
        return distFiltered
    }

    fun aStar(matrix: CharMatrix, costs: Map<Point, Int>): Int {
        fun hueristic(points: List<Point>): Int = points.maxOf(costs::getValue)

        val goal = matrix.getPointsAtChar('S')
        val start = matrix.getPointsAtChar('@')
        val fScore = mutableMapOf<List<Point>, Int>()
        val steps = mutableMapOf<List<Point>, Int>()
        fScore[start] = 0
        steps[start] = 0

        val queue = PriorityQueue<Pair<List<Point>, Int>>(compareBy { key -> fScore.getValue(key.first) })
        queue.add(start to 0)

        while (queue.isNotEmpty()) {
            val (current, stepCount) = queue.poll()

            if (current == goal) return stepCount

            for (dir in edges) {
                val next = matrix.getNext(current, dir)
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

    fun CharMatrix.getPointsAtChar(ch: Char): List<Point> {
        return this.filter { (_, char) -> char == ch }
            .map { (point, _) -> point }
            .sortedBy { point -> point.x }
            .toList()
    }

    fun CharMatrix.getNext(points: List<Point>, dir: Dir): List<Point> {
        return points.map { point ->
            if (this[point + dir] == '#') point else point + dir
        }
    }
}