package aoc


class Day11 : Day() {

    data class Instruction(
        val value: Long,
        val operator: Char,
        val conditionValue: Long? = null,
        val conditionOperator: Char? = null
    )

    fun parse(line: String): Instruction {
        val split = line.removePrefix("acc = ").split(" ")
        val operator = split[1][0]
        val value = (if (operator == '+') split[2] else split[0]).toLong()
        if (split.size == 3) return Instruction(value, operator)
        val conditionOperator = split[5][0]
        val conditionValue = split[6].toLong()
        return Instruction(value, operator, conditionValue, conditionOperator)
    }

    override fun solve(input: String): Pair<String, String> {
        val instructions = input.lines().map { parse(it) }
        return Pair(
            part1(instructions).toString(),
            part2(instructions).toString(),
        )
    }

    fun part1(instructions: List<Instruction>): Long {
        val functions: List<(Long) -> Long> = instructions.map { i ->
                val convert = when (i.operator) {
                    '+' -> { acc: Long -> acc + i.value }
                    else -> { acc: Long -> i.value - acc }
                }
                when (i.conditionOperator) {
                    '<' -> { acc -> if (acc < i.conditionValue!!) convert(acc) else acc }
                    '>' -> { acc -> if (acc > i.conditionValue!!) convert(acc) else acc }
                    else -> convert
                }
            }

        var acc = 2026L
        for (f in functions) {
            acc = f(acc)
        }
        return acc
    }

    fun part2(instructions: List<Instruction>): Long {
        val functions: List<(Range) -> List<Range>> = instructions.map { i ->
                val convert = when (i.operator) {
                    '+' -> { range: Range -> range + i.value }
                    else -> { range: Range -> i.value - range }
                }
                when (i.conditionOperator) {
                    '<' -> { range: Range -> range.convertSmallerThan(i.conditionValue!!, convert) }
                    '>' -> { range: Range -> range.convertLargeThan(i.conditionValue!!, convert) }
                    else -> { range: Range -> listOf(convert(range)) }
                }
            }
        
        fun mergeRanges(ranges: List<Range>): Range {
            return Range(ranges[0].from, ranges[0].to, ranges.sumOf { r -> r.count })
        }

        var acc = listOf(Range(Long.MIN_VALUE, Long.MAX_VALUE, 1L))
        for (f in functions) {
            acc = acc.flatMap { range -> f(range) }
                .groupBy { (from, to, _) -> Pair(from, to) }
                .map { (_, value) -> mergeRanges(value) }
        }
        return acc.filter { range -> range.contains(2026) }
            .sumOf { range -> range.count }
    }

    data class Range(val from: Long, val to: Long, val count: Long) {

        fun convertSmallerThan(at: Long, convert: (Range) -> Range): List<Range> {
            if (at <= from) return listOf(this)
            if (at > to) return listOf(convert(this))
            val smaller = Range(from, at - 1, count)
            val larger = Range(at, to, count)
            return listOf(convert(smaller), larger)
        }

        fun convertLargeThan(at: Long, convert: (Range) -> Range): List<Range> {
            if (at < from) return listOf(convert(this))
            if (at >= to) return listOf(this)
            val smaller = Range(from, at, count)
            val larger = Range(at + 1, to, count)
            return listOf(smaller, convert(larger))
        }

        fun contains(value: Long): Boolean {
            return value in from..to
        }

        operator fun plus(value: Long): Range {
            val newFrom = if (from == Long.MIN_VALUE) Long.MIN_VALUE else from + value
            val newTo = if (to == Long.MAX_VALUE) Long.MAX_VALUE else to + value
            return Range(newFrom, newTo, count)
        }
    }

    operator fun Long.minus(range: Range): Range {
        val newFrom = if (range.to == Long.MAX_VALUE) Long.MIN_VALUE else this - range.to
        val newTo = if (range.from == Long.MIN_VALUE) Long.MAX_VALUE else this - range.from
        return Range(newFrom, newTo, range.count)
    }
}