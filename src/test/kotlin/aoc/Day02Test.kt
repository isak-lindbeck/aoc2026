package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day02Test {
    @Test
    fun solve() {
        Assertions.assertEquals("11", Day02().solve("roygbv").first)
        Assertions.assertEquals("30", Day02().solve("vbgyor").first)
        Assertions.assertEquals("35", Day02().solve("vvvvvv").first)
        
        Assertions.assertEquals("33", Day02().solve("vrvbvg").second)
        Assertions.assertEquals("55", Day02().solve("groovyyoyo").second)
        Assertions.assertEquals("103", Day02().solve("roygbvroygbvroygbv").second)
    }

}