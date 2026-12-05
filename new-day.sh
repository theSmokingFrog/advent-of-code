#!/usr/bin/env bash
set -euo pipefail

usage() { echo "Usage: $0 <year> <day>   (e.g. $0 2025 3)" >&2; exit 1; }

[[ $# -eq 2 ]] || usage
YEAR="$1"
[[ "$YEAR" =~ ^20[0-9]{2}$ ]] || { echo "Invalid year: $YEAR" >&2; usage; }
[[ "$2" =~ ^[0-9]+$ ]] || { echo "Invalid day: $2" >&2; usage; }
DAY="$((10#$2))"   # strip leading zeros: "03" -> 3
(( DAY >= 1 && DAY <= 25 )) || { echo "Invalid day: $2" >&2; usage; }

ROOT="$(cd "$(dirname "$0")" && pwd)"
PKG="dev.nhoffmann.aoc.y${YEAR}.day${DAY}"
PKG_PATH="dev/nhoffmann/aoc/y${YEAR}/day${DAY}"

MAIN_DIR="$ROOT/src/main/kotlin/$PKG_PATH"
TEST_DIR="$ROOT/src/test/kotlin/$PKG_PATH"
RES_DIR="$ROOT/src/main/resources/inputs/$YEAR"
TEST_RES_DIR="$ROOT/src/test/resources/inputs/$YEAR"

SRC_FILE="$MAIN_DIR/Day${DAY}.kt"
README_FILE="$MAIN_DIR/readme.md"
TEST_FILE="$TEST_DIR/Day${DAY}Test.kt"
INPUT_FILE="$RES_DIR/day-${DAY}.txt"
TEST_INPUT_FILE="$TEST_RES_DIR/day-${DAY}-test.txt"

# Refuse to overwrite anything
for f in "$SRC_FILE" "$TEST_FILE" "$INPUT_FILE" "$TEST_INPUT_FILE"; do
  if [[ -e "$f" ]]; then
    echo "Already exists: ${f#$ROOT/}" >&2
    exit 1
  fi
done

mkdir -p "$MAIN_DIR" "$TEST_DIR" "$RES_DIR" "$TEST_RES_DIR"

cat > "$SRC_FILE" <<EOF
package ${PKG}

import dev.nhoffmann.aoc.load

fun solveDay${DAY}PartOne(loadedData: List<String>): Int {
    TODO()
}

fun solveDay${DAY}PartTwo(loadedData: List<String>): Int {
    TODO()
}

fun main() {
    val loadedData = load("/inputs/${YEAR}/day-${DAY}.txt")
    println("Solution to Day ${DAY}, Part 1 is '\${solveDay${DAY}PartOne(loadedData)}'")
    println("Solution to Day ${DAY}, Part 2 is '\${solveDay${DAY}PartTwo(loadedData)}'")
}
EOF

cat > "$TEST_FILE" <<EOF
package ${PKG}

import dev.nhoffmann.aoc.load
import org.assertj.core.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

class Day${DAY}Test {
    companion object {
        const val TEST_DATA_FILE = "/inputs/${YEAR}/day-${DAY}-test.txt"
    }

    private lateinit var lines: List<String>

    @BeforeEach
    internal fun setUp() {
        lines = load(TEST_DATA_FILE)
        Assertions.assertThat(lines).isNotEmpty
    }

    @Test
    fun solveDay${DAY}PartOneTest() {
        val result = solveDay${DAY}PartOne(lines)
        Assertions.assertThat(result).isEqualTo(0)
    }

    @Test
    fun solveDay${DAY}PartTwoTest() {
        val result = solveDay${DAY}PartTwo(lines)
        Assertions.assertThat(result).isEqualTo(0)
    }
}
EOF

touch "$README_FILE" "$INPUT_FILE" "$TEST_INPUT_FILE"

echo "Created harness for ${YEAR} day ${DAY}:"
for f in "$SRC_FILE" "$README_FILE" "$TEST_FILE" "$INPUT_FILE" "$TEST_INPUT_FILE"; do
  echo "  ${f#$ROOT/}"
done
