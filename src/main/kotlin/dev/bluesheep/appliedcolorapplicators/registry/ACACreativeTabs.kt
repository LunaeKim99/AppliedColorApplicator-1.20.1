package dev.bluesheep.appliedcolorapplicators.registry

import appeng.api.ids.AECreativeTabIds
import dev.bluesheep.appliedcolorapplicators.AppliedColorApplicators
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems.INFINITY_COLOR_APPLICATOR
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems.ITEMS
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.RegistryObject
import java.util.function.Supplier

object ACACreativeTabs {
    val CREATIVE_MODE_TABS: DeferredRegister<CreativeModeTab> =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AppliedColorApplicators.MODID)

    val TAB: RegistryObject<CreativeModeTab> = CREATIVE_MODE_TABS.register("main", Supplier {
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.appliedcolorapplicators"))
            .withTabsBefore(AECreativeTabIds.FACADES)
            .icon { ItemStack(INFINITY_COLOR_APPLICATOR) }
            .displayItems { _, output: CreativeModeTab.Output ->
                ITEMS.entries.forEach {
                    output.accept(it.get())
                }
            }
            .build()
    })
}
