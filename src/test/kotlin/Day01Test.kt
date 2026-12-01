import aoc.Day01
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Day01Test {
    @Test
    fun solve() {
        val ans = Day01.solve("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent())

        Assertions.assertEquals(186276,ans.first)
        Assertions.assertEquals(193050,ans.second)
    }

}