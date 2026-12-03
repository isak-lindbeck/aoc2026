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
                
                // double the coordinate values to represent halves with odd numbers, dx, dy implicitly halved
                val x3 = (x1 * 2) + dx - dy
                val y3 = (y1 * 2) + dy + dx

                val x4 = (x1 * 2) + dx + dy
                val y4 = (y1 * 2) + dy - dx
                
                // discard if any half coordinates
                if (x3 % 2 != 0 || y3 % 2 != 0) continue
                if (x4 % 2 != 0 || y4 % 2 != 0) continue
                
                if (matrix[x3 / 2, y3 / 2] != '#') continue
                if (matrix[x4 / 2, y4 / 2] != '#') continue

                if (dx == dy) sum1++
                sum2++
            }
        }

        return Pair(sum1, sum2)
    }
}