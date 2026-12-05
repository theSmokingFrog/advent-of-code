package dev.nhoffmann.aoc.y2026.day1

import dev.nhoffmann.aoc.loadInt

fun solveDay1PartOne(loadedIds: List<Int>): Int {
    return countIds(loadedIds)
        .sortedByDescending { it.value }
        .aggregatedByMultiply()
}

private fun List<Map.Entry<Int, Int>>.aggregatedByMultiply(): Int {
    return this
        .take(3)
        .map { it.key }
        .reduce { acc, i -> i * acc }
}

fun solveDay1PartTwo(loadedIds: List<Int>): Int {
    return countIds(loadedIds)
        .sortedBy { it.value }
        .aggregatedByMultiply()
}

private fun countIds(loadedIds: List<Int>): Set<Map.Entry<Int, Int>> {
    return loadedIds.groupingBy { it }
        .eachCount()
        .entries
}

fun main() {
    val loadedData = loadInt("/inputs/2026/day-1.txt")
    println("Solution to Day 1, Part 1 is '${solveDay1PartOne(loadedData)}'")
    println("Solution to Day 1, Part 2 is '${solveDay1PartTwo(loadedData)}'")
}
