package aoc.utils

class CharMatrix(val charArray: CharArray, val width: Int, val height: Int, val default: Char?) {

    constructor(width: Int, height: Int, default: Char?) : this(
        "$default".repeat(width * height).toCharArray(),
        height,
        width,
        default
    )

    constructor(str: String, default: Char?) : this(
        str.replace("\n", "").toCharArray(),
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
        return charArray[((height - (y + 1)) * width) + x]
    }

    operator fun set(x: Int, y: Int, value: Char) {
        if (x < 0 || y < 0) {
            throw IllegalArgumentException("No bueno!")
        }
        if (x >= width || y >= height) {
            throw IllegalArgumentException("No bueno!")
        }

        charArray[((height - (y + 1)) * width) + x] = value
    }

    override fun toString(): String {
        return (0..<height)
            .map { i -> charArray.sliceArray(i * width..<i * width + height).joinToString("") }
            .joinToString("\n")
    }


}