package aoc

import java.util.function.Function
import kotlin.math.absoluteValue
import kotlin.math.sign
import kotlin.math.sqrt

class Day06(
    val p1: Pair<Int, Int> = Pair(47, 30),
    val p2: Pair<Int, Int> = Pair(29, 59),
    val p3: Pair<Int, Int> = Pair(56, 35),
    val target: Int = 2026,
) : Day() {


    override fun solve(input: String): Pair<Long, Long> {
        val connections = parse(input)

        val corners = connections
            .filter({ (key, value) -> value.size == 2 })
            .map { (key, value) -> key }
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
            .map { (key, value) -> key }
            .find({ key -> distancesFromOrigo[key] == distancesFromTop[key] && distancesFromTop[key] == distancesFromRight[key] })!!

        val side = sqrt(connections.size.toDouble()).toInt() - 1
        fun findGridXY(id: Int): Pair<Int, Int> {
            val x = (distancesFromOrigo[id]!! + distancesFromTop[id]!! - side) / 2
            val y = (distancesFromOrigo[id]!! + distancesFromRight[id]!! - side) / 2
            return Pair(x, y)
        }

        val p1Grid = findGridXY(1)
        val p2Grid = findGridXY(2)
        val pTargetGrid = findGridXY(target)

        val gridDeltaOneToTwo = Pair(p1Grid.first - p2Grid.first, p1Grid.second - p2Grid.second)
        val alignedDeltaOneToTwo = Pair(p1.first - p2.first, p1.second - p2.second)

        var deltaXAligner = Pair(gridDeltaOneToTwo.first.sign * alignedDeltaOneToTwo.first.sign, 0)
        var deltaYAligner = Pair(0, gridDeltaOneToTwo.second.sign * alignedDeltaOneToTwo.second.sign)

        if (gridDeltaOneToTwo.first.absoluteValue != alignedDeltaOneToTwo.first.absoluteValue) {
            deltaXAligner = Pair(0, gridDeltaOneToTwo.second.sign * alignedDeltaOneToTwo.first.sign)
            deltaYAligner = Pair(gridDeltaOneToTwo.first.sign * alignedDeltaOneToTwo.second.sign, 0)
        }


        val gridDeltaOneToTarget = Pair(p1Grid.first - pTargetGrid.first, p1Grid.second - pTargetGrid.second)
        val fixedDelta = Pair(
            gridDeltaOneToTarget.first * deltaXAligner.first + gridDeltaOneToTarget.second * deltaXAligner.second,
            gridDeltaOneToTarget.first * deltaYAligner.first + gridDeltaOneToTarget.second * deltaYAligner.second
        )

        val targetPositionFixed = Pair(p1.first - fixedDelta.first, p1.second - fixedDelta.second)
        val concatenated = String.format("%d%d", targetPositionFixed.first, targetPositionFixed.second)

        return Pair(middle.toLong(), concatenated.toLong())
    }

    infix fun MutableMap<Int, MutableList<Int>>.distancesFrom(id: Int): MutableMap<Int, Int> {
        val connections = HashMap(this)

        val distancesFrom = mutableMapOf<Int, Int>()
        var queue = mutableListOf<Int>()
        distancesFrom.put(id, 0)
        queue.addAll(connections.remove(id)!!)

        var dist = 1
        while (connections.size > 0) {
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