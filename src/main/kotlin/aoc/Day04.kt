package aoc

import kotlin.math.min


class Day04 : Day() {
    
    override fun solve(input: String): Pair<Long, Long> {
        var ans1 = 0L
        for (line in input.lines()) {
            ans1 += getMinRepeat(line)
        }

        val oneLine = input.replace("\n", "")
        val ans2 = getMinRepeat(oneLine)


        return Pair(ans1, ans2)
    }

    infix fun String.match(other: String): Boolean {
        for (i in 0..<min(this.length, other.length)) {
            if (this[i] == '?' || other[i] == '?') continue
            if (this[i] == other[i]) continue
            return false
        }
        return true
    }
    
    infix fun List<String>.allMatches(other: List<String>): Boolean {
        for (chunk1 in this) for (chunk2 in other) {
            if (!chunk1.match(chunk2))
                return false
        }
        return true
    }

    private fun getMinRepeat(line: String): Long {
        for (i in 1..line.length) {
            val chunks = line.chunked(i).distinct()
            if (chunks.allMatches(chunks)) {
                return i.toLong()
            }
        }
        throw UnknownError("Should never happen!")
    }
}