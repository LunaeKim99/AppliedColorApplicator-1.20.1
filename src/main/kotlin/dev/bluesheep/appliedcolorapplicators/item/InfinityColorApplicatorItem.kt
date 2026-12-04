package dev.bluesheep.appliedcolorapplicators.item

import appeng.api.config.Actionable
import appeng.api.stacks.AEItemKey
import appeng.api.storage.StorageCells
import appeng.api.util.AEColor
import appeng.core.localization.Tooltips
import appeng.items.tools.powered.ColorApplicatorItem
import dev.bluesheep.appliedcolorapplicators.ACAConfig
import dev.bluesheep.appliedcolorapplicators.cells.InfinityDyesHandler
import dev.bluesheep.appliedcolorapplicators.cells.InfinityDyesInventory
import dev.bluesheep.appliedcolorapplicators.mixin.AEBasePoweredItemAccessor
import dev.bluesheep.appliedcolorapplicators.mixin.ColorApplicatorItemAccessor
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.world.inventory.tooltip.TooltipComponent
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level
import java.util.Optional

open class InfinityColorApplicatorItem(props: Properties) : ColorApplicatorItem(props) {
    init {
        (this as AEBasePoweredItemAccessor).`appliedColorApplicators$setPowerCapacity` {
            ACAConfig.BATTERY_COLOR_APPLICATOR.get().toDouble()
        }
    }

    override fun appendHoverText(
        stack: ItemStack,
        level: Level?,
        lines: MutableList<Component>,
        advancedTooltips: TooltipFlag
    ) {
        lines.add(Tooltips.energyStorageComponent(getAECurrentPower(stack), getAEMaxPower(stack)))
    }

    /**
     * AE2's basic cell handler is registered before this mod and claims every basic cell item, returning an empty
     * inventory for a color applicator. Opting out here lets the storage lookup fall through to our dye handler,
     * which is what actually exposes the virtual dye (and snowball) contents.
     */
    override fun isStorageCell(stack: ItemStack): Boolean {
        return false
    }

    override fun getTooltipImage(stack: ItemStack): Optional<TooltipComponent> {
        return InfinityDyesHandler.HANDLER.getTooltipImage(stack)
    }

    /**
     * The transparent color is backed by a hidden, infinite snowball that is deliberately not part of the cell's
     * displayed contents. Leaving this to the superclass would try to decrement that snowball and then clear the
     * selected color because its reported count is zero, so transparent mode is charged for AE only.
     */
    override fun consumeItem(applicator: ItemStack, paintItem: AEItemKey, simulate: Boolean): Boolean {
        if (paintItem == InfinityDyesInventory.SNOWBALL) {
            val mode = if (simulate) Actionable.SIMULATE else Actionable.MODULATE
            val power = ColorApplicatorItemAccessor.getPowerPerUse()
            return extractAEPower(applicator, power, mode) >= power
        }

        return super.consumeItem(applicator, paintItem, simulate)
    }

    /**
     * In 1.20.1 [ColorApplicatorItem.setActiveColor] only selects colors that are physically present in the
     * applicator's cell, and "transparent" is represented by a snowball. The infinity applicator always has every
     * color available, so a transparent selection is written to NBT directly instead of going through the storage
     * cell lookup (which would silently keep the previous color).
     */
    override fun setActiveColor(applicator: ItemStack, color: AEColor?) {
        if (color == AEColor.TRANSPARENT) {
            val snowball = CompoundTag()
            ItemStack(Items.SNOWBALL).save(snowball)
            applicator.orCreateTag.put(TAG_COLOR, snowball)
            return
        }

        super.setActiveColor(applicator, color)
    }

    private companion object {
        private const val TAG_COLOR = "color"
    }

    /**
     * The scroll cycle gains one extra entry after the last dye: Fluix / transparent. AE2's
     * [ColorApplicatorItem.cycleColors] can only walk what the cell advertises, and the snowball that
     * represents transparent is deliberately not advertised (tooltip, network view), so the cycle is
     * rebuilt here from the visible dyes plus that one hidden sentinel. Everything else - the cell's
     * partition/inverter filter, the NBT format and the default dye - stays as AE2 defines it.
     */
    override fun cycleColors(applicator: ItemStack, paintBall: ItemStack, direction: Int) {
        val inventory = StorageCells.getCellInventory(applicator, null)
        if (inventory !is InfinityDyesInventory) {
            super.cycleColors(applicator, paintBall, direction)
            return
        }

        val available = inventory.availableStacks
        val dyes = InfinityDyesInventory.DYES.filter { available.get(it) > 0L }
        val includesTransparent = inventory.isExtractable(InfinityDyesInventory.SNOWBALL)
        val cycleSize = dyes.size + if (includesTransparent) 1 else 0
        if (cycleSize == 0) {
            super.cycleColors(applicator, paintBall, direction)
            return
        }

        val current = if (paintBall.isEmpty) getColor(applicator) else paintBall
        if (current.isEmpty) {
            super.cycleColors(applicator, paintBall, direction)
            return
        }

        val currentIndex = if (current.item === Items.SNOWBALL) {
            dyes.size
        } else {
            val dyeIndex = dyes.indexOfFirst { it.item === current.item }
            if (dyeIndex < 0) {
                super.cycleColors(applicator, paintBall, direction)
                return
            }
            dyeIndex
        }

        val nextIndex = Math.floorMod(currentIndex + direction, cycleSize)
        val selected = if (nextIndex < dyes.size) {
            dyes[nextIndex].toStack()
        } else {
            ItemStack(Items.SNOWBALL)
        }

        val colorTag = CompoundTag()
        selected.save(colorTag)
        applicator.orCreateTag.put(TAG_COLOR, colorTag)
    }
}
