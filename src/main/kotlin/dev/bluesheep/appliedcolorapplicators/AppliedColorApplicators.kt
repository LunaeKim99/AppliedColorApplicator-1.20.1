package dev.bluesheep.appliedcolorapplicators

import appeng.api.client.StorageCellModels
import appeng.api.storage.StorageCells
import appeng.api.upgrades.Upgrades
import appeng.core.definitions.AEItems
import appeng.hooks.BlockToolDispenseItemBehavior
import com.mojang.logging.LogUtils
import dev.bluesheep.appliedcolorapplicators.cells.InfinityDyesHandler
import dev.bluesheep.appliedcolorapplicators.data.ACAItemModelProvider
import dev.bluesheep.appliedcolorapplicators.data.ACARecipeProvider
import dev.bluesheep.appliedcolorapplicators.registry.ACACreativeTabs
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.block.DispenserBlock
import net.minecraftforge.data.event.GatherDataEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.ModList
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.config.ModConfig
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
import org.slf4j.Logger
import thedarkcolour.kotlinforforge.forge.MOD_BUS
import thedarkcolour.kotlinforforge.forge.registerConfig

@Mod(AppliedColorApplicators.MODID)
@Mod.EventBusSubscriber(modid = AppliedColorApplicators.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
object AppliedColorApplicators {
    const val MODID: String = "appliedcolorapplicators"

    val LOGGER: Logger = LogUtils.getLogger()

    init {
        ACAItems.ITEMS.register(MOD_BUS)
        ACACreativeTabs.CREATIVE_MODE_TABS.register(MOD_BUS)

        registerConfig(ModConfig.Type.COMMON, ACAConfig.SPEC)

        if (ModList.get().isLoaded("ftbultimine")) {
            UltimineCompat.init()
        }
    }

    @SubscribeEvent
    fun commonSetup(event: FMLCommonSetupEvent) {
        event.enqueueWork {
            StorageCells.addCellHandler(InfinityDyesHandler.HANDLER)
            StorageCellModels.registerModel(ACAItems.INFINITY_DYES_CELL, rl("block/infinity_cell"))
            StorageCellModels.registerModel(ACAItems.INFINITY_COLOR_APPLICATOR, rl("block/infinity_cell"))
            StorageCellModels.registerModel(ACAItems.CREATIVE_COLOR_APPLICATOR, rl("block/infinity_cell"))

            DispenserBlock.registerBehavior(
                ACAItems.INFINITY_COLOR_APPLICATOR,
                BlockToolDispenseItemBehavior()
            )
            DispenserBlock.registerBehavior(
                ACAItems.CREATIVE_COLOR_APPLICATOR,
                BlockToolDispenseItemBehavior()
            )

            Upgrades.add(AEItems.INVERTER_CARD, ACAItems.INFINITY_DYES_CELL, 1)
            Upgrades.add(AEItems.ENERGY_CARD, ACAItems.INFINITY_COLOR_APPLICATOR, 2)
        }
    }

    @SubscribeEvent
    fun gatherData(event: GatherDataEvent) {
        val generator = event.generator

        if (event.includeServer()) {
            generator.addProvider(true, ACARecipeProvider(generator.packOutput))
        }

        if (event.includeClient()) {
            generator.addProvider(true, ACAItemModelProvider(generator.packOutput, event.existingFileHelper))
        }
    }

    fun rl(path: String): ResourceLocation {
        return ResourceLocation(MODID, path)
    }
}
