package aoc

import aoc.utils.CharMatrix
import aoc.utils.Dir
import aoc.utils.Point


class Day09 : Day() {

    val connectsDown = setOf('|', 'F', '7')
    val connectsUp = setOf('|', 'L', 'J')
    val connectsRight = setOf('-', 'F', 'L')
    val connectsLeft = setOf('-', '7', 'J')
    val allConnections = setOf('|', '-', 'F', '7', 'L', 'J')

    override fun solve(input: String): Pair<String, String> {
        val matrix = CharMatrix(input, '#')
        repairPartial(matrix)
        val fullyRepairedMatrix = repairFully(matrix)

        return Pair(
            matrix.calculateCost().toString(),
            fullyRepairedMatrix.calculateCost().toString()
        )
    }

    private fun repairFully(original: CharMatrix): CharMatrix {
        var matrix = original
        while (matrix.findFirst('.') != null) {
            val hasTwoCandidates = mutableMapOf<Point, Set<Char>>()
            matrix.forEach({ point, char ->
                if (char == '.') {
                    val candidates = matrix.getCandidates(point)
                    if (candidates.size == 2)
                        hasTwoCandidates[point] = candidates
                }
            })
            for ((point, candidates) in hasTwoCandidates) {
                val clone1 = matrix.clone()
                val clone2 = matrix.clone()
                clone1[point] = candidates.first()
                clone2[point] = candidates.last()
                repairPartial(clone1)
                repairPartial(clone2)
                val valid1 = clone1.mayBeValidLoop(point)
                val valid2 = clone2.mayBeValidLoop(point)
                if (valid1 && !valid2)
                    matrix = clone1
                if (valid2 && !valid1)
                    matrix = clone2
            }
        }
        return matrix
    }

    fun repairPartial(matrix: CharMatrix): Boolean {
        var done = false
        while (!done) {
            done = true
            for ((point, current) in matrix) {
                if (current != '.') continue

                val candidates = matrix.getCandidates(point)
                if (candidates.size == 1) {
                    matrix[point] = candidates.first()
                    done = false
                }

                if (candidates.isEmpty()) {
                    return false
                }
            }
        }

        return true
    }
    
    fun CharMatrix.getCandidates(point: Point): Set<Char> {
        val candidatesInclusive = allConnections.toMutableSet()
        val candidatesExclusive = allConnections.toMutableSet()

        fun check(c: Char, ins: Set<Char>, connects: Set<Char>) {
            if (c in ins)
                candidatesInclusive.retainAll(connects)
            else if (c != '.')
                candidatesExclusive.removeAll(connects)
        }
        check(this[point + Dir.UP], connectsDown, connectsUp)
        check(this[point + Dir.RIGHT], connectsLeft, connectsRight)
        check(this[point + Dir.DOWN], connectsUp, connectsDown)
        check(this[point + Dir.LEFT], connectsRight, connectsLeft)

        return candidatesExclusive.intersect(candidatesInclusive)
    }

    fun CharMatrix.calculateCost(): Long {
        var total = 0L

        for ((point, char) in this) {
            val posFactor = 1L + (point.x * 1000L) + (this.height - point.y - 1)
            val tileCost = when (char) {
                '|' -> 2L
                '-' -> 3L
                'F' -> 5L
                '7' -> 7L
                'L' -> 11L
                'J' -> 13L
                else -> 0L
            }
            total += tileCost * posFactor
        }
        return total
    }

    fun CharMatrix.mayBeValidLoop(startPoint: Point): Boolean {
        var dir = when (this[startPoint]) {
            '|' -> Dir.UP
            '-' -> Dir.RIGHT
            'F' -> Dir.RIGHT
            '7' -> Dir.DOWN
            'L' -> Dir.UP
            'J' -> Dir.LEFT
            else -> return false
        }
        var count = 1
        var nextPoint = startPoint + dir
        while (nextPoint != startPoint) {
            count++
            val next = this[nextPoint]
            if (next == '#') return false
            if (next == '.') return true

            dir = when (Pair(next, dir)) {
                Pair('|', Dir.UP) -> Dir.UP
                Pair('|', Dir.DOWN) -> Dir.DOWN
                Pair('-', Dir.LEFT) -> Dir.LEFT
                Pair('-', Dir.RIGHT) -> Dir.RIGHT
                Pair('F', Dir.UP) -> Dir.RIGHT
                Pair('F', Dir.LEFT) -> Dir.DOWN
                Pair('7', Dir.RIGHT) -> Dir.DOWN
                Pair('7', Dir.UP) -> Dir.LEFT
                Pair('L', Dir.LEFT) -> Dir.UP
                Pair('L', Dir.DOWN) -> Dir.RIGHT
                Pair('J', Dir.RIGHT) -> Dir.UP
                Pair('J', Dir.DOWN) -> Dir.LEFT
                else -> return false
            }
            nextPoint += dir
        }

        val goal = charArray.count { c -> c != '#' }
        return goal == count
    }
}