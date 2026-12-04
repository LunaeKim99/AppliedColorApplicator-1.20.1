package dev.bluesheep.appliedcolorapplicators

import appeng.api.implementations.blockentities.IColorableBlockEntity
import appeng.block.networking.CableBusBlock
import appeng.items.tools.powered.BlockRecolorer
import appeng.items.tools.powered.ColorApplicatorItem
import dev.ftb.mods.ftbultimine.api.rightclick.RegisterRightClickHandlerEvent
import dev.ftb.mods.ftbultimine.api.rightclick.RightClickHandler
import dev.ftb.mods.ftbultimine.shape.ShapeContext
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.InteractionHand
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3

object UltimineCompat {
    fun init() {
        RegisterRightClickHandlerEvent.REGISTER.register {
            it.registerHandler(ColorApplicatorRightClickHandler)
        }
    }

    private object ColorApplicatorRightClickHandler : RightClickHandler {
        override fun handleRightClickBlock(
            shapeContext: ShapeContext?,
            hand: InteractionHand,
            positions: Collection<BlockPos>?
        ): Int {
            val player = shapeContext?.player
            val stack = player?.getItemInHand(hand)
            val item = stack?.item as? ColorApplicatorItem

            if (item != null) {
                val color = item.getActiveColor(stack) ?: return 0

                if (player.isShiftKeyDown) {
                    val state = shapeContext.original
                    val recolored = BlockRecolorer.recolor(state.block, color)
                    if (state.block == recolored) {
                        if (state.block !is CableBusBlock &&
                            player.level().getBlockEntity(shapeContext.pos) !is IColorableBlockEntity
                        ) {
                            return 0
                        }
                    }
                }

                var clicked = 0
                for (pos in positions ?: emptyList()) {
                    if (color != item.getActiveColor(stack)) break
                    val context = BlockHitResult(Vec3.atBottomCenterOf(pos.above()), Direction.UP, pos, false)
                    if (stack.useOn(UseOnContext(player, hand, context)).consumesAction()) {
                        clicked++
                    }
                }
                return clicked
            }
            return 0
        }
    }
}
