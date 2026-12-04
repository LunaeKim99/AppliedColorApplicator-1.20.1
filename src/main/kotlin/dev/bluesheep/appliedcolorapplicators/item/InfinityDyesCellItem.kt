package dev.bluesheep.appliedcolorapplicators.item

import appeng.api.client.AEKeyRendering
import appeng.api.config.FuzzyMode
import appeng.api.stacks.AEItemKey
import appeng.api.storage.AEKeyFilter
import appeng.api.storage.StorageCells
import appeng.api.storage.cells.ICellWorkbenchItem
import appeng.api.upgrades.IUpgradeInventory
import appeng.api.upgrades.UpgradeInventories
import appeng.core.localization.GuiText
import appeng.core.localization.Tooltips
import appeng.items.AEBaseItem
import appeng.items.contents.CellConfig
import appeng.util.ConfigInventory
import dev.bluesheep.appliedcolorapplicators.cells.InfinityDyesHandler
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import net.minecraft.world.inventory.tooltip.TooltipComponent
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import java.util.Optional

class InfinityDyesCellItem(properties: Properties) : AEBaseItem(properties), ICellWorkbenchItem {
    override fun getFuzzyMode(stack: ItemStack): FuzzyMode {
        return FuzzyMode.IGNORE_ALL
    }

    override fun setFuzzyMode(stack: ItemStack, fzMode: FuzzyMode) {}

    override fun getConfigInventory(stack: ItemStack): ConfigInventory {
        return CellConfig.create(CELL_CONFIG_FILTER, stack)
    }

    override fun getUpgrades(stack: ItemStack): IUpgradeInventory {
        return UpgradeInventories.forItem(stack, 1)
    }

    @OnlyIn(Dist.CLIENT)
    override fun appendHoverText(
        stack: ItemStack,
        level: Level?,
        tooltipComponents: MutableList<Component>,
        tooltipFlag: TooltipFlag
    ) {
        val inventory = StorageCells.getCellInventory(stack, null) ?: return

        if (Screen.hasShiftDown()) {
            inventory.availableStacks.forEach {
                tooltipComponents.add(Tooltips.of(AEKeyRendering.getDisplayName(it.key)))
            }
        } else {
            tooltipComponents.add(Tooltips.of(GuiText.PressShiftForFullList))
        }
    }

    override fun getTooltipImage(stack: ItemStack): Optional<TooltipComponent> {
        return InfinityDyesHandler.HANDLER.getTooltipImage(stack)
    }

    private companion object {
        val CELL_CONFIG_FILTER: AEKeyFilter = AEKeyFilter { it is AEItemKey }
    }
}
