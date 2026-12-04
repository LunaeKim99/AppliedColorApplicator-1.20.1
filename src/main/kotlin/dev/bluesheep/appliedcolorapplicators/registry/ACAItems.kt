package dev.bluesheep.appliedcolorapplicators.registry

import dev.bluesheep.appliedcolorapplicators.AppliedColorApplicators
import dev.bluesheep.appliedcolorapplicators.item.CreativeColorApplicatorItem
import dev.bluesheep.appliedcolorapplicators.item.InfinityColorApplicatorItem
import dev.bluesheep.appliedcolorapplicators.item.InfinityDyesCellItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.Rarity
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import thedarkcolour.kotlinforforge.forge.registerObject

object ACAItems {
    val ITEMS: DeferredRegister<Item> =
        DeferredRegister.create(ForgeRegistries.ITEMS, AppliedColorApplicators.MODID)

    @JvmStatic
    val INFINITY_COLOR_APPLICATOR by ITEMS.registerObject("infinity_color_applicator") {
        InfinityColorApplicatorItem(
            Item.Properties()
                .stacksTo(1)
        )
    }

    @JvmStatic
    val CREATIVE_COLOR_APPLICATOR by ITEMS.registerObject("creative_color_applicator") {
        CreativeColorApplicatorItem(
            Item.Properties()
                .stacksTo(1)
                .rarity(Rarity.EPIC)
        )
    }

    @JvmStatic
    val INFINITY_DYES_CELL by ITEMS.registerObject("infinity_dyes_cell") {
        InfinityDyesCellItem(
            Item.Properties()
                .stacksTo(1)
        )
    }
}
