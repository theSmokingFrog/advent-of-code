package dev.nhoffmann.aoc.y2026.day3

import dev.nhoffmann.aoc.load

private const val TREE = '#'

private fun List<String>.isTree(row: Int, column: Int) = this.getOrNull(row)?.getOrNull(column) == TREE

fun solveDay3PartOne(grid: List<String>): Int {
    return grid.indices.sumOf { topRow ->
        val treeColumns = grid[topRow].indices.filter { column -> grid.isTree(topRow, column) }

        // Every pair of trees in a row forms the top edge of a potential square.
        // Its width is the side length, so the bottom edge is that many rows down.
        treeColumns.sumOf { topLeftColumn ->
            treeColumns
                .filter { it > topLeftColumn }
                .count { topRightColumn ->
                    val bottomRow = topRow + (topRightColumn - topLeftColumn)
                    grid.isTree(bottomRow, topLeftColumn) && grid.isTree(bottomRow, topRightColumn)
                }
        }
    }
}

fun solveDay3PartTwo(grid: List<String>): Int {
    val trees = grid.indices.flatMap { row ->
        grid[row].indices.filter { column -> grid.isTree(row, column) }.map { column -> row to column }
    }

    // Every pair of trees forms one edge of a potential square. Rotating that edge by 90°
    // gives the step to the two remaining corners. Only edges pointing right (and possibly
    // down) are used, so every square is counted exactly once.
    return trees.sumOf { [firstRow, firstColumn] ->
        trees.count { [secondRow, secondColumn] ->
            val rowStep = secondRow - firstRow
            val columnStep = secondColumn - firstColumn
            columnStep > 0 && rowStep >= 0 &&
                grid.isTree(firstRow + columnStep, firstColumn - rowStep) &&
                grid.isTree(secondRow + columnStep, secondColumn - rowStep)
        }
    }
}

fun main() {
    val loadedData = load("/inputs/2026/day-3.txt")
    println("Solution to Day 3, Part 1 is '${solveDay3PartOne(loadedData)}'")
    println("Solution to Day 3, Part 2 is '${solveDay3PartTwo(loadedData)}'")
}
