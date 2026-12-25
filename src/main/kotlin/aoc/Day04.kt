package aoc

import kotlin.math.min


class Day04 : Day() {

    override fun solve(input: String): Pair<String, String> {
        var ans1 = 0L
        for (line in input.lines())
            ans1 += getMinRepeat(line)

        val oneLine = input.replace("\n", "")
        val ans2 = getMinRepeat(oneLine)

        return Pair(ans1.toString(), ans2.toString())
    }

    infix fun Char.match(other: Char): Boolean {
        return this == other || this == '?' || other == '?'
    }

    infix fun String.match(other: String): Boolean {
        val shortestLength = min(length, other.length)
        return (0..<shortestLength).all { i -> this[i].match(other[i]) }
    }

    infix fun List<String>.allMatches(other: List<String>): Boolean {
        for (str1 in this) for (str2 in other)
            if (!str1.match(str2))
                return false
        return true
    }

    private fun getMinRepeat(line: String): Long {
        for (i in 1..line.length) {
            val chunks = line.chunked(i).distinct()
            if (chunks.allMatches(chunks))
                return i.toLong()
        }
        throw UnknownError("Should never happen!")
    }
}