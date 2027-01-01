package net.aspw.client.features.module.impl.visual

import net.aspw.client.Launch
import net.aspw.client.event.EventTarget
import net.aspw.client.event.Render3DEvent
import net.aspw.client.event.UpdateEvent
import net.aspw.client.features.module.Module
import net.aspw.client.features.module.ModuleCategory
import net.aspw.client.features.module.ModuleInfo
import net.aspw.client.utils.render.RenderUtils
import net.aspw.client.utils.timer.MSTimer
import net.minecraft.block.BlockBed
import net.minecraft.client.renderer.GlStateManager
import net.minecraft.util.BlockPos
import java.awt.Color

/**
 * Ported from CrossSine's BedESP
 * (net.ccbluex.liquidbounce.features.module.modules.visual.BedESP).
 * Source: https://github.com/shxp3/CrossSine (GPL-3.0).
 */
@ModuleInfo(name = "BedESP", category = ModuleCategory.VISUAL)
class BedESP : Module() {
    private val searchTimer = MSTimer()
    private val posList: MutableList<Pair<BlockPos, BlockPos>> = mutableListOf()

    @EventTarget
    fun onUpdate(event: UpdateEvent) {
        if (!searchTimer.hasTimePassed(1000L)) return

        val world = mc.theWorld ?: return
        synchronized(posList) {
            posList.clear()

            for (tile in world.loadedTileEntityList) {
                val pos = tile.pos
                val state = world.getBlockState(pos)

                if (state.block is BlockBed &&
                    state.getValue(BlockBed.PART) == BlockBed.EnumPartType.FOOT
                ) {
                    val facing = state.getValue(BlockBed.FACING)
                    val head = pos.offset(facing)
                    posList.add(Pair(pos, head))
                }
            }
        }

        searchTimer.reset()
    }

    @EventTarget
    fun onRender3D(event: Render3DEvent) {
        val world = mc.theWorld ?: return

        synchronized(posList) {
            for ((foot, head) in posList) {
                if (world.getBlockState(foot).block !is BlockBed) continue

                RenderUtils.drawBlockBox(foot, head, bedColor(), false)
            }
        }
        GlStateManager.resetColor()
    }

    private fun bedColor(): Color {
        val theme = Launch.moduleManager.getModule(Gui::class.java)?.generateColor() ?: Color.WHITE
        return Color(theme.red, theme.green, theme.blue, 80)
    }

    override fun onDisable() {
        synchronized(posList) {
            posList.clear()
        }
    }
}
