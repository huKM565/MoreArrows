package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object LavaArrow : AbstractArrow() {
    override fun hit(event: ProjectileHitEvent) {
        val hitBlock = event.hitBlock
        val hitFace = event.hitBlockFace

        val targetBlock = if (hitBlock != null && hitFace != null) {
            hitBlock.getRelative(hitFace)
        } else {
            event.entity.location.block
        }

        targetBlock.type = Material.LAVA

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
            event.entity.remove()
        }, 1)
    }

    override fun getItemId() = "lava_arrow"
    override fun getParticle() = Particle.DRIPPING_LAVA

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta
        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("lava.title"))
        meta.color = Color.fromRGB(255, 80, 0)
    }

    fun init() {}

    override fun getResourcePackData() = ResourcePackData(
        "textures/lava_arrow.png"
    )
}
