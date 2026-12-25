package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day04Test {
    @Test
    fun solve_1() {
        Assertions.assertEquals("5", Day04().solve("o??v???y").first)
        Assertions.assertEquals("4", Day04().solve("??bg?v??").first)
        Assertions.assertEquals("1", Day04().solve("??b?????").first)
        Assertions.assertEquals("1", Day04().solve("???").first)
        Assertions.assertEquals(
            "16", Day04().solve(
                """
                    rgbrgbrgbr
                    ?rv
                    o??v???y
                    ??bg?v??
                    ??b?????
                    ???
                    """.trimIndent()
            ).first
        )
    }
    @Test
    fun solve_2() {
        Assertions.assertEquals(
            "16", Day04().solve(
                """
                    rro??
                    ?g
                    ?g???
                    ??r?????
                    ??g?
                    ??
                    yy?v?o
                    ???v
                    b?g??
                    ?y??v?or
                    ????r?o
                    ??
                    ?????
                    ?r??v?r
                    """.trimIndent()
            ).second
        )
    }

}