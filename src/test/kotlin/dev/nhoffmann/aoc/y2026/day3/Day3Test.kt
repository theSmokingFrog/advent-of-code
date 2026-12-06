package dev.nhoffmann.aoc.y2026.day3

import dev.nhoffmann.aoc.load
import org.assertj.core.api.Assertions
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day3Test {
    companion object {
        private fun testFile(index: Int) = "/inputs/2026/day-3-test-$index.txt"

        @JvmStatic
        fun partOneTestDataSets(): Stream<Arguments> {
            return Stream.of(
                // one square each
                Arguments.of(testFile(1), 1),
                Arguments.of(testFile(2), 1),
                Arguments.of(testFile(3), 1),
                Arguments.of(testFile(4), 1),
                // two squares each
                Arguments.of(testFile(5), 2),
                Arguments.of(testFile(6), 2),
                Arguments.of(testFile(7), 2),
                Arguments.of(testFile(8), 2),
                // four small and one large
                Arguments.of(testFile(9), 5),
                // fully filled 5x5 grid
                Arguments.of(testFile(10), 30),
            )
        }

        @JvmStatic
        fun partTwoTestDataSets(): Stream<Arguments> {
            return Stream.of(
                // one square each (test-1 is shared with Part 1)
                Arguments.of(testFile(1), 1),
                Arguments.of(testFile(11), 1),
                Arguments.of(testFile(12), 1),
                Arguments.of(testFile(13), 1),
                // four small, a medium and a large square each
                Arguments.of(testFile(14), 6),
                Arguments.of(testFile(15), 6),
                // shared with Part 1, where it contains only one grid-aligned square
                Arguments.of(testFile(4), 5),
                // fully filled 7x7 grid
                Arguments.of(testFile(16), 196),
            )
        }
    }

    @ParameterizedTest
    @MethodSource("partOneTestDataSets")
    fun solveDay3PartOneTest(testDataFile: String, expectedResult: Int) {
        val lines = load(testDataFile)
        Assertions.assertThat(lines).isNotEmpty

        val result = solveDay3PartOne(lines)
        Assertions.assertThat(result).isEqualTo(expectedResult)
    }

    @ParameterizedTest
    @MethodSource("partTwoTestDataSets")
    fun solveDay3PartTwoTest(testDataFile: String, expectedResult: Int) {
        val lines = load(testDataFile)
        Assertions.assertThat(lines).isNotEmpty

        val result = solveDay3PartTwo(lines)
        Assertions.assertThat(result).isEqualTo(expectedResult)
    }
}
