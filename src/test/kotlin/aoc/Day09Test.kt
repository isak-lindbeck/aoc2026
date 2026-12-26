package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day09Test {
    @Test
    fun solve() {
        val result = Day09().solve(
            """
                ..........
                .|.F..|...
                ..|....-..
                ...L.F-..J
                L...#...-.
                .....-...|
                ..7#L..|..
                |.........
                ..||..-.-.
                ..........
            """.trimIndent()
        )
        Assertions.assertEquals("1853455", result.first)
        Assertions.assertEquals("2663193", result.second)
    }

}