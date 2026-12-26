package aoc.utils

enum class Dir(val dx: Int, val dy: Int) {
    UP(0,1),
    RIGHT(1,0),
    DOWN(0,-1),
    LEFT(-1, 0)
}