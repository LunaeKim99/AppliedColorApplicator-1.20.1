package dev.bluesheep.appliedcolorapplicators

import net.minecraftforge.common.ForgeConfigSpec

object ACAConfig {
    private val BUILDER = ForgeConfigSpec.Builder()

    val BATTERY_COLOR_APPLICATOR: ForgeConfigSpec.ConfigValue<Int> = BUILDER
        .defineInRange("battery.infinityColorApplicator", 20000, 0, Int.MAX_VALUE)

    val SPEC: ForgeConfigSpec = BUILDER.build()
}
