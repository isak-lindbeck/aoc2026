package aoc


class Day02 : Day() {

    override fun solve(input: String): Pair<String, String> {
        val sorted = input.toCharArray()
            .sortedBy("rvbgyo"::indexOf)
            .joinToString("")

        return Pair(calc(input).toString(), calc(sorted).toString())
    }

    private fun calc(input: String): Long {
        var current = 'r'
        var sum = 0L
        for (c in input) {
            val idx1 = "roygbv".indexOf(current)
            val idx2 = "roygbv".indexOf(c)
            var dist = idx2 - idx1
            if (dist < 1)
                dist += 6
            sum += dist
            current = c
        }
        return sum
    }
}