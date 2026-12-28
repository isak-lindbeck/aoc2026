package aoc.utils

data class Entry(val point: Point, val char: Char)

class CharMatrix(val charArray: CharArray, val width: Int, val height: Int, val default: Char?) : Iterable<Entry> {

    constructor(width: Int, height: Int, default: Char?) : this(
        "$default".repeat(width * height).toCharArray(),
        width,
        height,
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

    operator fun get(p: Point): Char {
        return get(p.x, p.y)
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

    operator fun set(p: Point, value: Char) {
        set(p.x, p.y, value)
    }

    override fun toString(): String {
        return (0..<height)
            .map { i -> charArray.sliceArray(i * width..<i * width + width).joinToString("") }
            .joinToString("\n")
    }

    fun forEach(action: (Point, Char) -> Unit) {
        for ((point, value) in this) {
            action.invoke(point, value)
        }
    }

    fun findFirst(predicate: (Char) -> Boolean): Point? {
        for ((point, value) in this) {
            if (predicate(value)) {
                return point
            }
        }
        return null
    }

    fun findFirst(char: Char): Point? {
        return findFirst({ c -> c == char })
    }

    fun clone(): CharMatrix {
        return CharMatrix(charArray.clone(), width, height, default)
    }

    private class CharMatrixIterator(private val matrix: CharMatrix) : Iterator<Entry> {
        private var index = 0
        override fun next(): Entry {
            if (index >= matrix.charArray.size) {
                throw IndexOutOfBoundsException()
            }
            val x = index % matrix.width
            val y = index / matrix.width
            index++
            return Entry(Point(x, y), matrix[x, y])
        }

        override fun hasNext(): Boolean {
            return index < matrix.charArray.size
        }
    }

    override fun iterator(): Iterator<Entry> {
        return CharMatrixIterator(this)
    }

    fun asSequence(): Sequence<Entry> {
        return Sequence { iterator() }
    }

}