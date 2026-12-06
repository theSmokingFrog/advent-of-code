package dev.nhoffmann.aoc.y2026.day2

import org.assertj.core.api.Assertions
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Day2Test {
    companion object {
        @JvmStatic
        fun partOneTestDataSets(): Stream<Arguments> {
            return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35),

            )
        }

        @JvmStatic
        fun partTwoTestDataSets(): Stream<Arguments> {
            return Stream.of(
                Arguments.of("rybryb", 32),
                Arguments.of("vrvbvg", 33),
                Arguments.of("groovyyoyo", 55),
                Arguments.of("roygbvroygbvroygbv", 103),

            )
        }
    }

    @ParameterizedTest
    @MethodSource("partOneTestDataSets")
    fun solveDay2PartOneZippingTest(input: String, expectedResult: Int) {
        val result = solveDay2PartOneZipping(input)
        Assertions.assertThat(result).isEqualTo(expectedResult)
    }

    @ParameterizedTest
    @MethodSource("partOneTestDataSets")
    fun solveDay2PartOneIterativeTest(input: String, expectedResult: Int) {
        val result = solveDay2PartOneIterative(input)
        Assertions.assertThat(result).isEqualTo(expectedResult)
    }

    @ParameterizedTest
    @MethodSource("partTwoTestDataSets")
    fun solveDay2PartTwoTest(input: String, expectedResult: Int) {
        val result = solveDay2PartTwo(input)
        Assertions.assertThat(result).isEqualTo(expectedResult)
    }
}
