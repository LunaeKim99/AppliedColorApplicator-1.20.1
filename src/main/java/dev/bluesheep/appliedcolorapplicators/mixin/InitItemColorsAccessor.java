package dev.bluesheep.appliedcolorapplicators.mixin;

import appeng.init.client.InitItemColors;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = InitItemColors.class, remap = false)
public interface InitItemColorsAccessor {
    @Invoker("getColorApplicatorColor")
    static int getColorApplicatorColor(ItemStack itemStack, int idx) {
        throw new AssertionError();
    }
}
