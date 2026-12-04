package dev.bluesheep.appliedcolorapplicators.cells

import appeng.api.stacks.GenericStack
import appeng.api.storage.cells.ICellHandler
import appeng.api.storage.cells.ISaveProvider
import appeng.api.storage.cells.StorageCell
import appeng.core.AEConfig
import appeng.items.storage.StorageCellTooltipComponent
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems
import net.minecraft.world.inventory.tooltip.TooltipComponent
import net.minecraft.world.item.ItemStack
import java.util.Optional

class InfinityDyesHandler private constructor() : ICellHandler {
    companion object {
        val HANDLER = InfinityDyesHandler()
    }

    override fun isCell(stack: ItemStack?): Boolean {
        if (stack == null) return false

        return stack.`is`(ACAItems.INFINITY_DYES_CELL) ||
            stack.`is`(ACAItems.INFINITY_COLOR_APPLICATOR) ||
            stack.`is`(ACAItems.CREATIVE_COLOR_APPLICATOR)
    }

    override fun getCellInventory(stack: ItemStack?, host: ISaveProvider?): StorageCell? {
        return if (isCell(stack)) InfinityDyesInventory(stack ?: ItemStack.EMPTY) else null
    }

    fun getTooltipImage(stack: ItemStack): Optional<TooltipComponent> {
        val handler = getCellInventory(stack, null) ?: return Optional.empty()

        if (!AEConfig.instance().isTooltipShowCellContent) {
            return Optional.empty()
        }

        val maxCountShown = AEConfig.instance().tooltipMaxCellContentShown
        val allStacks = handler.availableStacks.toList()
        val hasMoreContent = allStacks.size > maxCountShown
        val shownStacks = if (hasMoreContent) allStacks.subList(0, maxCountShown) else allStacks

        return Optional.of(
            StorageCellTooltipComponent(
                emptyList(),
                shownStacks.map { GenericStack(it.key, 1) },
                hasMoreContent,
                false
            )
        )
    }
}
