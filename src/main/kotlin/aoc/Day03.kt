package aoc


class Day03 : Day() {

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

    override fun solve(input: String): Pair<Long, Long> {
        val matrix = CharMatrix(input, '.')
        var sum1 = 0L
        var sum2 = 0L
        for (x1 in 0..<matrix.width) for (y1 in 0..<matrix.height) {
            for (x2 in x1..<matrix.width) for (y2 in y1 + 1..<matrix.height) {
                if (x1 == x2 && y1 == y2) continue
                if (matrix[x1, y1] != '#') continue
                if (matrix[x2, y2] != '#') continue

                val dx = x2 - x1
                val dy = y2 - y1

                // x10 coordinate to represent halves with 5 
                val middleX = (x1 * 10) + (dx * 5)
                val middleY = (y1 * 10) + (dy * 5)

                // discard if any half coordinates
                val x3 = middleX - (dy * 5)
                val y3 = middleY + (dx * 5)
                if (x3 % 10 != 0 || y3 % 10 != 0 || matrix[x3 / 10, y3 / 10] != '#') continue

                val x4 = middleX + (dy * 5)
                val y4 = middleY - (dx * 5)
                if (x4 % 10 != 0 || y4 % 10 != 0 || matrix[x4 / 10, y4 / 10] != '#') continue

                sum2++

                if (dx == dy) sum1++
            }
        }

        return Pair(sum1, sum2)
    }
}