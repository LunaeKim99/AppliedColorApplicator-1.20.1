package dev.bluesheep.appliedcolorapplicators.item

import appeng.api.config.AccessRestriction
import appeng.api.config.Actionable
import dev.bluesheep.appliedcolorapplicators.mixin.ColorApplicatorItemAccessor
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level

class CreativeColorApplicatorItem(props: Properties) : InfinityColorApplicatorItem(props) {
    override fun appendHoverText(
        stack: ItemStack,
        level: Level?,
        lines: MutableList<Component>,
        advancedTooltips: TooltipFlag
    ) {}

    override fun isBarVisible(stack: ItemStack): Boolean {
        return false
    }

    override fun getAECurrentPower(`is`: ItemStack?): Double {
        return ColorApplicatorItemAccessor.getPowerPerUse() + 1
    }

    override fun extractAEPower(stack: ItemStack?, amount: Double, mode: Actionable?): Double {
        if (mode == Actionable.SIMULATE) return getAECurrentPower(stack)
        return 0.0
    }

    override fun injectAEPower(stack: ItemStack?, amount: Double, mode: Actionable?): Double {
        return amount
    }

    override fun getPowerFlow(stack: ItemStack?): AccessRestriction {
        return AccessRestriction.READ
    }
}
