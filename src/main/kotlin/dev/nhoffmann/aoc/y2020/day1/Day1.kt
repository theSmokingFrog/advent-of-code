package dev.nhoffmann.aoc.y2020.day1

import dev.nhoffmann.aoc.load

fun solveDayOnePartOne(numbers: List<Int>): Int {
    (val first, val second) = numbers.withIndex()
        .flatMap { (val index, val value) -> numbers.subList(index, numbers.lastIndex).map { value to it } }
        .first { (val first, val second) -> first + second == 2020 }

    return first * second
}

fun solveDayOnePartTwo(numbers: List<Int>): Int {
    (val first, val second, val third) = numbers.withIndex()
        .flatMap { (val index, val value) -> numbers.subList(index, numbers.lastIndex).map { value to it } }
        .flatMap { (val first, val second) -> numbers.map { Triple(first, second, it) } }
        .first { (val first, val second, val third) -> first + second + third == 2020 }

    return first * second * third
}

fun main() {
    val numbers = load("/inputs/2020/day-1.txt").map { Integer.parseInt(it) }
    println("Solution to Day 1, Part 1 is '${solveDayOnePartOne(numbers)}'")
    println("Solution to Day 1, Part 2 is '${solveDayOnePartTwo(numbers)}'")
}

