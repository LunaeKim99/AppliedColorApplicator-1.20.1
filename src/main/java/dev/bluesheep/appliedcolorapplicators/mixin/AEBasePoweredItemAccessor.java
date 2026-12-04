package dev.bluesheep.appliedcolorapplicators.mixin;

import appeng.items.tools.powered.powersink.AEBasePoweredItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.DoubleSupplier;

@Mixin(value = AEBasePoweredItem.class, remap = false)
public interface AEBasePoweredItemAccessor {
    @Mutable
    @Accessor("powerCapacity")
    void appliedColorApplicators$setPowerCapacity(DoubleSupplier powerCapacity);
}
