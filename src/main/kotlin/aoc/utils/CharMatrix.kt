package aoc.utils

class CharMatrix(val str: String, val width: Int, val height: Int, val default: Char?) {

    constructor(str: String, default: Char?) : this(
        str.replace("\n", ""),
        str.lines()[0].length,
        str.lines().size,
        default
    )

    operator fun get(x: Int, y: Int): Char {
        if (x < 0 || y < 0) {
            return default!!
        }
        if (x >= width || y >= height) {
            return default!!
        }
        return str[((height - (y + 1)) * width) + x]
    }
}