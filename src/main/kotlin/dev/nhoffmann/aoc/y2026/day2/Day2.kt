package dev.nhoffmann.aoc.y2026.day2

import dev.nhoffmann.aoc.loadAsSingle

private const val BASE_SEQUENCE = "roygbv"

fun solveDay2PartOneIterative(program: String): Int {
    var curIdx = 0
    var position = 0

    program.forEach { instruction ->
        val tarIdx = BASE_SEQUENCE.indexOf(instruction)
        position += (tarIdx - curIdx - 1).mod(BASE_SEQUENCE.length) + 1
        curIdx = tarIdx
    }

    return position
}

fun solveDay2PartOneZipping(program: String): Int {
    return "r$program" // for example: "robbvb" -> put the start position in front
        .map(BASE_SEQUENCE::indexOf)  // [0, 1, 4, 4, 5, 4]
        .zipWithNext { currentPos, targetPos -> (targetPos - currentPos - 1).mod(BASE_SEQUENCE.length) + 1 } // pairs: (0,1) (1,4) (4,4) (4,5) (5,4)  dist: 1 3 6 1 5
        .sum()
}

fun solveDay2PartTwo(program: String): Int {
    val greedyOrder = BASE_SEQUENCE.first() + BASE_SEQUENCE.drop(1).reversed()

    val rearrangedProgram = program.toList()
        .sortedBy(greedyOrder::indexOf)
        .joinToString(separator = "")

    return solveDay2PartOneZipping(rearrangedProgram)
}

fun main() {
    val loadedData = loadAsSingle("/inputs/2026/day-2.txt")
    println("Solution to Day 2, Part 1 (Iterative) is '${solveDay2PartOneIterative(loadedData)}'")
    println("Solution to Day 2, Part 1 (Zipping) is '${solveDay2PartOneZipping(loadedData)}'")
    println("Solution to Day 2, Part 2 is '${solveDay2PartTwo(loadedData)}'")
}
