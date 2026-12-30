package aoc

import java.io.File

fun main() {

    val days = listOf<Day>(
        Day01(),
        Day02(),
        Day03(),
        Day04(),
        Day05(),
        Day06(),
        Day07(),
        Day08(),
        Day09(),
        Day10(),
        Day11(),
    )

    for (day in days.size ..days.size) {
        println(fmtDay(day))
        val result = days[day - 1].solve(readInput(day))
        val answer = readAns(day)

        check(result.first, answer.first)
        check(result.second, answer.second)
        println()
    }
}

private fun fmtDay(day: Int): String = "day${day.toString().padStart(2, '0')}"

fun readInput(day: Int) = readInput(fmtDay(day))

fun readInput(day: String): String {
    return File("src/main/resources/inputs/$day.txt").readText().trim()
}

fun readAns(day: Int) = readAns(fmtDay(day))

fun readAns(day: String): Pair<String, String> {
    try {
        val str = File("src/main/resources/answer/$day.txt").readText()
        val split = str.split("\n")

        return Pair(split[0], split[1])
    } catch (_: Exception) {
        return Pair("0", "0")
    }
}

fun check(result: String, answer: String) {
    if (answer == "0" || answer == "") {
        printlnUnknown(result)
        return
    }
    if (result != answer) {
        printlnErr("$result != ${answer}")
    } else {
        printlnOk(result)
    }
}

fun printlnOk(str: String) {
    val green = "\u001b[32m"
    val reset = "\u001b[0m"

    println(green + str + reset)
}

fun printlnUnknown(str: String) {
    val blue = "\u001b[34m"
    val reset = "\u001b[0m"

    println(blue + str + reset)
}

fun printlnErr(str: String) {
    val red = "\u001b[31m"
    val reset = "\u001b[0m"

    println(red + str + reset)
}