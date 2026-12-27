package aoc.utils

data class Point(val x: Int, val y: Int) {

    operator fun plus(dir: Dir): Point {
        return Point(x + dir.dx, y + dir.dy)
    }
    
    operator fun plus(other: Point): Point {
        return Point(x + other.x, y + other.y)
    }
    
    operator fun minus(other: Point): Point {
        return Point(x - other.x, y - other.y)
    }
    
    operator fun times(other: Point): Point {
        return Point(x * other.x, y * other.y)
    }
}