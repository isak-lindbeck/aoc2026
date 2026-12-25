package aoc

import com.microsoft.z3.*


class Day07 : Day() {
    typealias Maths = ArithExpr<RealSort?>?

    data class NamedPos(val x: RealExpr, val y: RealExpr)

    override fun solve(input: String): Pair<Long, Long> {

        val ctx = Context()
        val solver = ctx.mkSolver()

        val named = { s: String -> NamedPos(ctx.mkRealConst("x_$s"), ctx.mkRealConst("y_$s")) }
        val eq = ctx::mkEq
        val add = { v1: Maths, v2: Maths -> ctx.mkAdd(v1, v2) }
        val div = { v1: Maths, v2: Maths -> ctx.mkDiv(v1, v2) }
        fun String.asReal(): RatNum = ctx.mkReal(toInt())
        fun Int.asReal(): RatNum = ctx.mkReal(this)

        fun parseIsAt(str: String) {
            val split1 = str.split(" is at ")
            val split2 = split1[1].split(',')

            val at = named(split1[0])
            val atX = split2[0].asReal()
            val atY = split2[1].asReal()

            solver.add(
                eq(at.x, atX),
                eq(at.y, atY)
            )
        }

        fun parseIsFrom(str: String) {
            val split1 = str.split(" is ", " from ")
            val split2 = split1[1].split(",")

            val to = named(split1[0])
            val from = named(split1[2])
            val dx = split2[0].asReal()
            val dy = split2[1].asReal()

            solver.add(
                eq(to.x, add(from.x, dx)),
                eq(to.y, add(from.y, dy))
            )
        }

        fun parseIsBetween(str: String) {
            val split1 = str.split(" is between ")
            val split2 = split1[1].split(" and ")

            val between = named(split1[0])
            val from = named(split2[0])
            val to = named(split2[1])

            solver.add(
                eq(between.x, div(add(from.x, to.x), 2.asReal())),
                eq(between.y, div(add(from.y, to.y), 2.asReal()))
            )
        }

        for (line in input.lines()) {
            if (line.contains("is at"))
                parseIsAt(line)
            if (line.contains("from"))
                parseIsFrom(line)
            if (line.contains("is between"))
                parseIsBetween(line)
        }

        if (solver.check() != Status.SATISFIABLE) {
            throw UnknownError("No solution found: " + solver.check())
        }
        val model: Model = solver.getModel()

        fun getXY(pos: String): Long {
            try {
                val p = named(pos)
                val x = model.evaluate(p.x, false)
                val y = model.evaluate(p.y, false)
                return String.format("%s%s", x, y).toLong()
            } catch (_: Exception) {
                return 0
            }
        }

        val ans1 = getXY("SHOVEL")
        val ans2 = getXY("X")
        
        ctx.close()

        return Pair(ans1, ans2)
    }
}