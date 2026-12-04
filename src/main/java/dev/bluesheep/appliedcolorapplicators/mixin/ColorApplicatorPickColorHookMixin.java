package dev.bluesheep.appliedcolorapplicators.mixin;

import appeng.core.definitions.ItemDefinition;
import appeng.hooks.ColorApplicatorPickColorHook;
import dev.bluesheep.appliedcolorapplicators.item.InfinityColorApplicatorItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Makes AE2's middle-click "pick color" hook treat the infinity color applicator like a regular color applicator.
 * <p>
 * The original NeoForge source used MixinExtras' {@code @ModifyExpressionValue} to replace the held stack with a plain
 * color applicator stack. Forge 1.20.1 runs vanilla methods under SRG names while this mixin application is
 * {@code remap = false} and the mod ships no refmap, so the vanilla {@code Player} hand accessors cannot be targeted
 * by name. Instead the two {@code ItemDefinition.isSameAs(ItemStack)} calls inside {@code onPickColor} are redirected,
 * which is the exact comparison that decides whether the hook runs and only references AE2-owned members.
 */
@Mixin(value = ColorApplicatorPickColorHook.class, remap = false)
public class ColorApplicatorPickColorHookMixin {
    @Redirect(
            method = "onPickColor",
            at = @At(
                    value = "INVOKE",
                    target = "Lappeng/core/definitions/ItemDefinition;isSameAs(Lnet/minecraft/world/item/ItemStack;)Z",
                    ordinal = 0
            )
    )
    private static boolean redirectOffhandCheck(ItemDefinition<?> definition, ItemStack held) {
        return isInfinityApplicator(held) || definition.isSameAs(held);
    }

    @Redirect(
            method = "onPickColor",
            at = @At(
                    value = "INVOKE",
                    target = "Lappeng/core/definitions/ItemDefinition;isSameAs(Lnet/minecraft/world/item/ItemStack;)Z",
                    ordinal = 1
            )
    )
    private static boolean redirectMainHandCheck(ItemDefinition<?> definition, ItemStack held) {
        return isInfinityApplicator(held) || definition.isSameAs(held);
    }

    private static boolean isInfinityApplicator(ItemStack held) {
        return held.getItem() instanceof InfinityColorApplicatorItem;
    }
}
