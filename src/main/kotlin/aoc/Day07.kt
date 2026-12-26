package aoc

import com.microsoft.z3.*


class Day07 : Day() {
    typealias Maths = ArithExpr<RealSort?>?

    data class NamedPos(val x: RealExpr, val y: RealExpr)

    override fun solve(input: String): Pair<String, String> {

        val ctx = Context()
        val solver = ctx.mkSolver()

        val named = { s: String -> NamedPos(ctx.mkRealConst("x_$s"), ctx.mkRealConst("y_$s")) }
        
        infix fun Maths.eq(that: Maths): BoolExpr = ctx.mkEq(this, that)
        infix fun Maths.add(that: Maths): Maths = ctx.mkAdd(this, that)
        infix fun Maths.div(that: Maths): Maths = ctx.mkDiv(this, that)

        fun String.asReal(): RatNum = ctx.mkReal(toInt())
        fun Int.asReal(): RatNum = ctx.mkReal(this)

        fun parseIsAt(str: String) {
            val split1 = str.split(" is at ")
            val split2 = split1[1].split(',')

            val at = named(split1[0])
            val atX = split2[0].asReal()
            val atY = split2[1].asReal()

            solver.add(
                at.x eq atX,
                at.y eq atY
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
                to.x eq (from.x add dx),
                to.y eq (from.y add dy)
            )
        }

        fun parseIsBetween(str: String) {
            val split1 = str.split(" is between ")
            val split2 = split1[1].split(" and ")

            val between = named(split1[0])
            val from = named(split2[0])
            val to = named(split2[1])

            solver.add(
                between.x eq ((from.x add to.x) div 2.asReal()),
                between.y eq ((from.y add to.y) div 2.asReal()),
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

        fun getXY(pos: String): String {
            try {
                val p = named(pos)
                val x = model.evaluate(p.x, false)
                val y = model.evaluate(p.y, false)
                return String.format("%s,%s", x, y)
            } catch (_: Exception) {
                return ""
            }
        }

        val ans1 = getXY("SHOVEL")
        val ans2 = getXY("X")

        ctx.close()

        return Pair(ans1, ans2)
    }
}