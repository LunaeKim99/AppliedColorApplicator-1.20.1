package dev.bluesheep.appliedcolorapplicators.data

import dev.bluesheep.appliedcolorapplicators.AppliedColorApplicators
import dev.bluesheep.appliedcolorapplicators.registry.ACAItems
import net.minecraft.data.PackOutput
import net.minecraftforge.client.model.generators.ItemModelProvider
import net.minecraftforge.common.data.ExistingFileHelper

/**
 * Only the dyes cell uses a generated model. The applicator models are hand-written Blockbench models under
 * `src/generated/resources` (the 1.21.1 AE2 geometry, retargeted at this mod's textures), so generating them here
 * would overwrite them with the old `parent`-only models on the next `runData`.
 */
class ACAItemModelProvider(output: PackOutput, existingFileHelper: ExistingFileHelper) : ItemModelProvider(
    output,
    AppliedColorApplicators.MODID,
    existingFileHelper
) {
    override fun registerModels() {
        basicItem(ACAItems.INFINITY_DYES_CELL)
    }
}
