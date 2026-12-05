package dev.nhoffmann.aoc.y2022.day5

import java.util.*

class CrateMover9001(override val crateStacks: CrateStacks, override val rearrangementProcedure: List<Instruction>) : Crane {
    private val pickedUpCrates = Stack<String>()

    override fun rearrangeCrates() {
        rearrangementProcedure.forEach { (val crateAmount, val sourceStack, val targetStack) ->
            val source = crateStacks.get(sourceStack)
            val target = crateStacks.get(targetStack)
            val crateRange = crateAmount.downTo(1)

            crateRange.forEach { _ -> pickedUpCrates.push(source.pop()) }
            crateRange.forEach { _ -> target.push(pickedUpCrates.pop()) }
        }
    }
}
