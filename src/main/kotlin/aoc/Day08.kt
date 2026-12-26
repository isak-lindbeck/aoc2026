package aoc


class Day08 : Day() {

    override fun solve(input: String): Pair<String, String> {

        val lines = input.lines()
        val seed = lines[0].removePrefix("Seed: ")
        val pwStart = lines[1].removePrefix("Password start: ").toLong()
        val pwLength = lines[2].removePrefix("Password length: ").toLong()

        fun getOriginIdx(idx: Long): Long {
            var steps = 0L
            var sum = seed.length.toLong()
            while (sum < idx)
                sum += (++steps)
            return sum - idx + steps
        }

        fun getCharAt(idx: Long): Char {
            var originIdx = idx
            while (originIdx > seed.length)
                originIdx = getOriginIdx(originIdx)
            return seed[originIdx.toInt() - 1]
        }

        fun getPasswordAt(idx: Long): String {
            var ret = ""
            for (i in 0..<pwLength)
                ret += getCharAt(idx + i)
            return ret
        }

        return Pair(
            getPasswordAt(pwStart),
            getPasswordAt(pwStart + 100000000000000),
        )
    }
}