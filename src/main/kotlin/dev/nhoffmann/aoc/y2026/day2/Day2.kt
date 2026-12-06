package dev.nhoffmann.aoc.y2026.day2

import dev.nhoffmann.aoc.loadAsSingle

private const val BASE_SEQUENCE = "roygbv"


fun solveDay2PartOne(program: String): Int {
    val charsAsString = program.toCharArray().map { it.toString() }
    var current = "r"
    var length = 0
    for (c in charsAsString) {
        val curIdx = BASE_SEQUENCE.indexOf(current)
        val tarIdx = BASE_SEQUENCE.indexOf(c)

        val calculated = tarIdx - curIdx
        length += if (calculated > 0) { calculated } else { BASE_SEQUENCE.length + calculated }
        current = c
    }

    return length
}

fun solveDay2PartTwo(program: String): Int {
    TODO()
}

fun main() {
    val loadedData = loadAsSingle("/inputs/2026/day-2.txt")
    println("Solution to Day 2, Part 1 is '${solveDay2PartOne(loadedData)}'")
    println("Solution to Day 2, Part 2 is '${solveDay2PartTwo(loadedData)}'")
}
