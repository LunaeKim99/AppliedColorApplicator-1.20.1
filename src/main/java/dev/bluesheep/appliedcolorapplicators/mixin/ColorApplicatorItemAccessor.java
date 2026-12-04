package dev.bluesheep.appliedcolorapplicators.mixin;

import appeng.items.tools.powered.ColorApplicatorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ColorApplicatorItem.class, remap = false)
public interface ColorApplicatorItemAccessor {
    @Accessor("POWER_PER_USE")
    static double getPowerPerUse() {
        throw new AssertionError();
    }
}
