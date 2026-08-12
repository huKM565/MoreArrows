package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.World
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object WaterArrow : AbstractArrow() {
    override fun hit(event: ProjectileHitEvent) {
        val location = event.entity.location
        val world = location.world

        if (world?.environment == World.Environment.NETHER) {
            world.spawnParticle(Particle.CLOUD, location, 12, 0.3, 0.3, 0.3, 0.05)
            world.spawnParticle(Particle.SMOKE, location, 6, 0.2, 0.2, 0.2, 0.02)
            world.playSound(location, Sound.BLOCK_FIRE_EXTINGUISH, 1f, 1.2f)
            Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
                event.entity.remove()
            }, 1)
            return
        }

        val hitBlock = event.hitBlock
        val hitFace = event.hitBlockFace

        val targetBlock = if (hitBlock != null && hitFace != null) {
            hitBlock.getRelative(hitFace)
        } else {
            location.block
        }

        targetBlock.type = Material.WATER

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
            event.entity.remove()
        }, 1)
    }

    override fun getItemId() = "water_arrow"
    override fun getParticle() = Particle.DRIPPING_WATER

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta
        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("water.title"))
        meta.color = Color.fromRGB(0, 120, 255)
    }

    override fun getResourcePackData() = ResourcePackData(
        "textures/water_arrow.png"
    )

    fun init() {}
}
