package dev.bluesheep.appliedcolorapplicators.cells

import appeng.api.config.Actionable
import appeng.api.networking.security.IActionSource
import appeng.api.stacks.AEItemKey
import appeng.api.stacks.AEKey
import appeng.api.stacks.KeyCounter
import appeng.api.storage.cells.CellState
import appeng.api.storage.cells.ICellWorkbenchItem
import appeng.api.storage.cells.StorageCell
import appeng.core.definitions.AEItems
import appeng.items.tools.powered.ColorApplicatorItem
import appeng.util.prioritylist.IPartitionList
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.DyeColor
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items

class InfinityDyesInventory(val stack: ItemStack) : StorageCell {
    companion object {
        /** The 16 vanilla dyes, in dye-name order, which is the order the applicator cycles through. */
        val DYES: List<AEItemKey> = DyeColor.values().map {
            AEItemKey.of(
                BuiltInRegistries.ITEM.get(
                    ResourceLocation("minecraft", "${it.getName()}_dye")
                )
            )
        }

        /**
         * AE2's color applicator maps a snowball to the transparent color, so the applicators must be able to pull
         * one out to clear a block. It is never displayed and cannot be inserted, so the applicator does not turn
         * into an infinite snowball source on an ME network.
         */
        val SNOWBALL: AEItemKey = AEItemKey.of(Items.SNOWBALL)
    }

    val partitionList: IPartitionList
    val isInverted: Boolean

    /** Keys exposed for display, tooltips and network storage: dyes only, never the hidden snowball. */
    private val displayKeys: List<AEKey>

    /** Keys the applicator may pull from: the dyes, plus the hidden snowball for its transparent mode. */
    private val extractableKeys: List<AEKey>

    init {
        val cell = stack.item as? ICellWorkbenchItem

        val builder = IPartitionList.builder()
        builder.addAll(cell?.getConfigInventory(stack)?.keySet() ?: emptySet())
        partitionList = builder.build()

        isInverted = cell?.getUpgrades(stack)?.isInstalled(AEItems.INVERTER_CARD) ?: false

        val matchesFilter: (AEKey) -> Boolean = {
            partitionList.isEmpty || partitionList.isListed(it) xor isInverted
        }

        displayKeys = DYES.filter(matchesFilter)

        val extractableSource: List<AEItemKey> =
            if (stack.item is ColorApplicatorItem) DYES + SNOWBALL else DYES
        extractableKeys = extractableSource.filter(matchesFilter)
    }

    override fun getStatus(): CellState {
        return CellState.TYPES_FULL
    }

    override fun getIdleDrain(): Double {
        return 1.0
    }

    override fun persist() {}

    override fun extract(what: AEKey?, amount: Long, mode: Actionable?, source: IActionSource?): Long {
        if (extractableKeys.contains(what)) {
            return amount
        }
        return 0
    }

    override fun insert(what: AEKey?, amount: Long, mode: Actionable?, source: IActionSource?): Long {
        if (displayKeys.contains(what)) {
            return amount
        }
        return 0
    }

    override fun getDescription(): Component {
        return stack.hoverName
    }

    override fun getAvailableStacks(out: KeyCounter) {
        displayKeys.forEach {
            out.add(it, Int.MAX_VALUE.toLong())
        }
    }

    /** Whether the applicator may pull [key] out: the dyes plus the hidden snowball, after config filtering. */
    fun isExtractable(key: AEKey): Boolean {
        return extractableKeys.contains(key)
    }

    override fun isPreferredStorageFor(what: AEKey?, source: IActionSource?): Boolean {
        return displayKeys.contains(what)
    }
}
