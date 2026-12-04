package dev.bluesheep.appliedcolorapplicators

import appeng.init.client.InitItemModelsProperties
import appeng.items.tools.powered.ColorApplicatorItem
import dev.bluesheep.appliedcolorapplicators.AppliedColorApplicators.rl
import dev.bluesheep.appliedcolorapplicators.mixin.InitItemColorsAccessor
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems
import net.minecraft.client.renderer.item.ItemProperties
import net.minecraft.client.renderer.item.ItemPropertyFunction
import net.minecraft.util.FastColor
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.client.event.ModelEvent
import net.minecraftforge.client.event.RegisterColorHandlersEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent

@Mod.EventBusSubscriber(
    modid = AppliedColorApplicators.MODID,
    bus = Mod.EventBusSubscriber.Bus.MOD,
    value = [Dist.CLIENT]
)
object AppliedColorApplicatorsClient {
    @SubscribeEvent
    fun additionalModelRegistry(event: ModelEvent.RegisterAdditional) {
        event.register(rl("block/infinity_cell"))
    }

    @SubscribeEvent
    fun clientSetup(event: FMLClientSetupEvent) {
        event.enqueueWork {
            val coloredPredicate = ItemPropertyFunction { stack, _, _, _ ->
                val applicator = stack.item as? ColorApplicatorItem
                if (applicator?.getActiveColor(stack) != null) 1f else 0f
            }

            ItemProperties.register(
                ACAItems.INFINITY_COLOR_APPLICATOR,
                InitItemModelsProperties.COLORED_PREDICATE_ID,
                coloredPredicate
            )
            ItemProperties.register(
                ACAItems.CREATIVE_COLOR_APPLICATOR,
                InitItemModelsProperties.COLORED_PREDICATE_ID,
                coloredPredicate
            )
        }
    }

    @SubscribeEvent
    fun registerItemColors(event: RegisterColorHandlersEvent.Item) {
        event.register(
            { stack, tintIndex ->
                val color = InitItemColorsAccessor.getColorApplicatorColor(stack, tintIndex)
                FastColor.ARGB32.color(
                    255,
                    FastColor.ARGB32.red(color),
                    FastColor.ARGB32.green(color),
                    FastColor.ARGB32.blue(color)
                )
            },
            ACAItems.INFINITY_COLOR_APPLICATOR,
            ACAItems.CREATIVE_COLOR_APPLICATOR
        )
    }
}
