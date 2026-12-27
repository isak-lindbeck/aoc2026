package aoc

import aoc.utils.Point
import java.util.function.Function
import kotlin.math.absoluteValue
import kotlin.math.sign
import kotlin.math.sqrt

class Day06(
    val p1: Point = Point(47, 30),
    val p2: Point = Point(29, 59),
    val target: Int = 2026,
) : Day() {


    override fun solve(input: String): Pair<String, String> {
        val connections = parse(input)

        val corners = connections
            .filter({ (_, value) -> value.size == 2 })
            .map { (key, _) -> key }
            .toMutableList()

        val discardedCorner = corners.random()
        corners.remove(discardedCorner)

        val origoCorner = corners.maxBy { i -> connections.distancesFrom(discardedCorner)[i]!! }
        corners.remove(origoCorner)
        val topLeftCorner = corners[0]
        val bottomRightCorner = corners[1]

        val distancesFromOrigo = connections.distancesFrom(origoCorner)
        val distancesFromTop = connections.distancesFrom(topLeftCorner)
        val distancesFromRight = connections.distancesFrom(bottomRightCorner)

        val middle = connections
            .map { (key, _) -> key }
            .find({ key -> distancesFromOrigo[key] == distancesFromTop[key] && distancesFromTop[key] == distancesFromRight[key] })!!

        val side = sqrt(connections.size.toDouble()).toInt() - 1
        fun findGridXY(id: Int): Point {
            val x = (distancesFromOrigo[id]!! + distancesFromTop[id]!! - side) / 2
            val y = (distancesFromOrigo[id]!! + distancesFromRight[id]!! - side) / 2
            return Point(x, y)
        }

        val p1Grid = findGridXY(1)
        val p2Grid = findGridXY(2)
        val pTargetGrid = findGridXY(target)

        val gridDeltaOneToTwo = p1Grid - p2Grid
        val alignedDeltaOneToTwo = p1 - p2

        var deltaXAligner = Point(gridDeltaOneToTwo.x.sign * alignedDeltaOneToTwo.x.sign, 0)
        var deltaYAligner = Point(0, gridDeltaOneToTwo.y.sign * alignedDeltaOneToTwo.y.sign)

        if (gridDeltaOneToTwo.x.absoluteValue != alignedDeltaOneToTwo.x.absoluteValue) {
            deltaXAligner = Point(0, gridDeltaOneToTwo.y.sign * alignedDeltaOneToTwo.x.sign)
            deltaYAligner = Point(gridDeltaOneToTwo.x.sign * alignedDeltaOneToTwo.y.sign, 0)
        }

        val gridDeltaOneToTarget = Point(p1Grid.x - pTargetGrid.x, p1Grid.y - pTargetGrid.y)
        val dx = gridDeltaOneToTarget * deltaXAligner
        val dy = gridDeltaOneToTarget * deltaYAligner
        val fixedDelta = Point(dx.x + dx.y, dy.x + dy.y)

        val targetPositionFixed = p1 - fixedDelta
        val concatenated = String.format("%d%d", targetPositionFixed.x, targetPositionFixed.y)

        return Pair(middle.toString(), concatenated)
    }

    infix fun MutableMap<Int, MutableList<Int>>.distancesFrom(id: Int): MutableMap<Int, Int> {
        val connections = HashMap(this)

        val distancesFrom = mutableMapOf<Int, Int>()
        var queue = mutableListOf<Int>()
        distancesFrom[id] = 0
        queue.addAll(connections.remove(id)!!)

        var dist = 1
        while (connections.isNotEmpty()) {
            val nextQueue = mutableListOf<Int>()
            while (queue.isNotEmpty()) {
                val nextId = queue.removeLast()
                val removed = connections.remove(nextId)
                if (removed != null) {
                    distancesFrom[nextId] = dist
                    nextQueue.addAll(removed.filter { i -> !distancesFrom.containsKey(i) })
                }
            }
            queue = nextQueue
            dist++
        }

        return distancesFrom
    }

    private fun parse(input: String): MutableMap<Int, MutableList<Int>> {
        val connections = mutableMapOf<Int, MutableList<Int>>()

        for (s in input.lines()) {
            val split = s.split('-', ',').map(String::toInt)
            val key = split[0]
            val elements = split.subList(1, split.size)
            val c = connections.computeIfAbsent(key, Function { _ -> mutableListOf() })
            c.addAll(elements)
            for (e in elements) {
                val l = connections.computeIfAbsent(e, Function { _ -> mutableListOf() })
                l.add(key)
            }
        }
        return connections
    }
}