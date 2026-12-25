package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day06Test {

    @Test
    fun solve() {
        val result = Day06(
            p1 = Pair(11,20),
            p2 = Pair(10,22),
            p3 = Pair(12,20),
            target = 7,
        ).solve(
            """
                        7-8
                        6-9,8
                        1-4,6
                        5-7,6,2
                        9-2,4
                        3-1
                        8-3
                    """.trimIndent()
        )
        Assertions.assertEquals("6", result.first)
        Assertions.assertEquals("1222", result.second)
    }

}