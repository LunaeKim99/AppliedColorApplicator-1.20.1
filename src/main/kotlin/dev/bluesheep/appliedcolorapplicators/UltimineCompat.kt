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
import net.minecraft.core.Vec3i
import net.minecraft.world.InteractionHand
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3

object UltimineCompat {
    /**
     * Shapeless mode only merges blocks matching `merge_tags_shapeless`, which does not
     * include AE2 cable bus blocks, so Ultimine hands us zero (sometimes one) position.
     * Walk the cable bus network ourselves instead. Only the six axis neighbours are
     * considered, so the search never leaves a cable bus block.
     */
    private val CABLE_NEIGHBOUR_OFFSETS: List<Vec3i> =
        Direction.values().map { it.normal }

    fun init() {
        RegisterRightClickHandlerEvent.REGISTER.register {
            it.registerHandler(ColorApplicatorRightClickHandler)
        }
    }

    private object ColorApplicatorRightClickHandler : RightClickHandler {
        override fun handleRightClickBlock(
            context: ShapeContext?,
            hand: InteractionHand,
            positions: Collection<BlockPos>?
        ): Int {
            val shapeContext = context ?: return 0
            val player = shapeContext.player ?: return 0
            val stack = player.getItemInHand(hand)
            val item = stack.item as? ColorApplicatorItem ?: return 0
            val color = item.getActiveColor(stack) ?: return 0

            if (player.isShiftKeyDown) {
                val state = shapeContext.original
                val recolored = BlockRecolorer.recolor(state.block, color)
                if (state.block == recolored &&
                    state.block !is CableBusBlock &&
                    player.level().getBlockEntity(shapeContext.pos) !is IColorableBlockEntity
                ) {
                    return 0
                }
            }

            val face = shapeContext.face ?: Direction.UP

            var clicked = 0
            for (pos in resolveTargets(shapeContext, player.level(), positions)) {
                if (color != item.getActiveColor(stack)) break
                val hit = BlockHitResult(Vec3.atCenterOf(pos), face, pos, false)
                if (stack.useOn(UseOnContext(player, hand, hit)).consumesAction()) {
                    clicked++
                }
            }
            return clicked
        }
    }

    /**
     * Tunnel and shaped modes already return the correct cable positions. Shapeless mode
     * cannot identify cable bus blocks through its tag matcher, so when it returns at
     * most the clicked block, substitute the connected cable bus network.
     */
    private fun resolveTargets(
        shapeContext: ShapeContext,
        level: Level,
        positions: Collection<BlockPos>?
    ): Collection<BlockPos> {
        val provided = positions ?: emptyList()
        val clickedCableBus = shapeContext.original.block is CableBusBlock

        if (clickedCableBus && provided.size <= 1) {
            return connectedCableBusPositions(level, shapeContext.pos, shapeContext.maxBlocks)
        }
        return provided
    }

    private fun connectedCableBusPositions(
        level: Level,
        origin: BlockPos,
        maxBlocks: Int
    ): List<BlockPos> {
        val limit = maxBlocks.coerceAtLeast(1)
        val found = ArrayList<BlockPos>(minOf(limit, 64))
        val visited = HashSet<BlockPos>()
        val open = ArrayDeque<BlockPos>()

        fun consider(candidate: BlockPos) {
            if (!visited.add(candidate)) return
            if (level.getBlockState(candidate).block !is CableBusBlock) return
            open.addLast(candidate)
        }

        consider(origin)
        while (open.isNotEmpty() && found.size < limit) {
            val pos = open.removeFirst()
            found.add(pos)

            if (found.size >= limit) break
            for (offset in CABLE_NEIGHBOUR_OFFSETS) {
                consider(pos.offset(offset))
            }
        }
        return found
    }
}
