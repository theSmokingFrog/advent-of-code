package dev.nhoffmann.aoc.y2022.day5

class CrateMover9000(override val crateStacks: CrateStacks, override val rearrangementProcedure: List<Instruction>) : Crane {
    override fun rearrangeCrates() {
        rearrangementProcedure.forEach { (val crateAmount, val sourceStack, val targetStack) ->
            val source = crateStacks.get(sourceStack)
            val target = crateStacks.get(targetStack)

            crateAmount.downTo(1).forEach { _ -> target.push(source.pop()) }
        }
    }

}
