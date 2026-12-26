package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day08Test {
    @Test
    fun solve() {
        val result = Day08().solve(
            """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        )
        Assertions.assertEquals("dceacbed", result.first)
        Assertions.assertEquals("edebcaac", result.second)
    }

}