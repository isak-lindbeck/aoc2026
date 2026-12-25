package aoc

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day03Test {

    @ParameterizedTest
    @MethodSource("scenarios")
    fun solve(answer1: Long, answer2: Long, input: String) {
        val result = Day03().solve(input.trimIndent())
        Assertions.assertEquals(answer1.toString(), result.first)
        Assertions.assertEquals(answer2.toString(), result.second)
    }

    companion object {
        @JvmStatic
        fun scenarios(): Stream<Arguments> {
            return Stream.of(
                Arguments.of(
                    1, 1,
                    """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                    """
                ),

                Arguments.of(
                    1, 1,
                    """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....
                    """
                ),

                Arguments.of(
                    1, 1,
                    """
                    .....
                    .....
                    .##..
                    .##..
                    .....
                    """
                ),

                Arguments.of(
                    2, 2,
                    """
                    #..#
                    .##.
                    .##.
                    #..#
                    """
                ),


                Arguments.of(
                    2, 2,
                    """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#
                    """
                ),


                Arguments.of(
                    2, 4,
                    """
                    #...#..
                    .......
                    ..#...#
                    .......
                    #...#..
                    .......
                    ..#...#
                    """
                ),


                Arguments.of(
                    2, 3,
                    """
                    .##..
                    .##.#
                    .....
                    #.##.
                    ..##.
                    """
                ),


                Arguments.of(
                    5, 6,
                    """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#
                    """
                ),


                Arguments.of(
                    30, 50,
                    """
                    #####
                    #####
                    #####
                    #####
                    #####
                    """
                ),


                Arguments.of(
                    0, 1,
                    """
                    .#...
                    ....#
                    .....
                    #....
                    ...#.
                    """
                ),


                Arguments.of(
                    0, 1,
                    """
                    ..#..
                    .....
                    #...#
                    .....
                    ..#..
                    """
                ),


                Arguments.of(
                    0, 1,
                    """
                    ....#..
                    .......
                    #......
                    .......
                    ......#
                    .......
                    ..#....
                    """
                ),


                Arguments.of(
                    5, 6,
                    """
                    #..#..#
                    .......
                    .......
                    #..#..#
                    .......
                    .......
                    #..#..#
                    """
                ),

                Arguments.of(
                    0, 6,
                    """
                    ..#....
                    ....#..
                    .#....#
                    ...#...
                    #....#.
                    ..#....
                    ....#..
                    """
                ),


                Arguments.of(
                    1, 5,
                    """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """
                ),


                Arguments.of(
                    91, 196,
                    """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    """
                ),
            )
        }
    }

}