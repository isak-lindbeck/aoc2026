package aoc.utils

data class Point(val x: Int, val y: Int) {

    operator fun plus(dir: Dir): Point {
        return Point(x + dir.dx, y + dir.dy)
    }
}