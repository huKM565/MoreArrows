package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.block.BlockFace
import org.bukkit.block.data.Directional
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object TorchArrow : AbstractArrow() {
    override fun hit(event: ProjectileHitEvent) {
        val hitBlock = event.hitBlock
        val hitFace = event.hitBlockFace

        if (hitBlock != null && hitFace != null) {
            val targetBlock = hitBlock.getRelative(hitFace)

            if (targetBlock.type.isAir) {
                when (hitFace) {
                    BlockFace.UP -> targetBlock.type = Material.TORCH
                    BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST -> {
                        targetBlock.type = Material.WALL_TORCH
                        val data = targetBlock.blockData as Directional
                        data.facing = hitFace
                        targetBlock.blockData = data
                    }
                    else -> {}
                }
            }
        }

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
            event.entity.remove()
        }, 1)
    }

    override fun getItemId() = "torch_arrow"
    override fun getParticle() = Particle.FLAME

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta
        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("torch.title"))
        meta.color = Color.fromRGB(255, 160, 0)
    }

    fun init() {}

    override fun getResourcePackData() = ResourcePackData(
        "textures/torch_arrow.png"
    )
}
