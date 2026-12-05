package aoc


class Day05 : Day() {

    override fun solve(input: String): Pair<Long, Long> {
        val split = input.replace(" ", "")
            .trim('[', ']')
            .split("][")

        val functions = split.map(::toFunction) + toFunction("noop")
        
        val numbersThreeFunctions = mutableSetOf<Int>()
        for (f1 in functions) for (f2 in functions) for (f3 in functions) {
            val value = f1(f2(f3(0)))
            numbersThreeFunctions.add(value)
        }
        
        val numbersInfiniteFunctions = mutableSetOf<Int>()
        fun calc(i: Int) {
            if (i >= 10_000) return
            if (!numbersInfiniteFunctions.add(i)) return
            for (f in functions) calc(f(i))
        }
        calc(0)        

        return Pair(numbersThreeFunctions.sum().toLong(), numbersInfiniteFunctions.sum().toLong())
    }

    private fun toFunction(str: String): (Int) -> Int = when {
        str.length == 1 -> { i: Int -> i * 10 + str.toInt() }
        str.startsWith("*") -> { i: Int -> i * str.last().digitToInt() }
        str.startsWith("/") -> { i: Int -> i / str.last().digitToInt() }
        str == "bksp" -> { i: Int -> i / 10 }
        str == "oct" -> { i: Int -> String.format("%o", i).toInt() }
        str == "noop" -> { i -> i }
        else -> { i: Int ->
            i.toString()
                .replace(str.first(), str.last())
                .toInt()
        }
    }
}