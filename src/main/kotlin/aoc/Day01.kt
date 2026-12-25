package aoc

class Day01 : Day() {

    override fun solve(input: String): Pair<String, String> {
        val groupedByCount = input.lines()
            .groupingBy { it.toLong() }
            .eachCount()

        val sortedByCount = groupedByCount
            .asSequence()
            .sortedBy { (_, value) -> value }

        val ans1 = sortedByCount
            .drop(groupedByCount.size - 3)
            .map { (key, _) -> key }
            .reduce { acc, i -> acc * i }

        val ans2 = sortedByCount
            .take(3)
            .map { (key, _) -> key }
            .reduce { acc, i -> acc * i }

        return Pair(ans1.toString(), ans2.toString())
    }
}