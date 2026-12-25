package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day05Test {

    @Test
    fun solve() {
        val result = Day05().solve("[9] [*9] [/2] [1->9] [oct] [bksp]")
        Assertions.assertEquals("4268", result.first)
        Assertions.assertEquals("35332647", result.second)
    }

}