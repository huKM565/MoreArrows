package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.entity.Arrow
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import ru.hukm.moreArrows.Config
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object ExplosionArrow : AbstractArrow() {
    override fun hit(event: ProjectileHitEvent) {
        val uuid = event.entity.ownerUniqueId
        val player = if (uuid != null) Bukkit.getPlayer(uuid) else null

        event.entity.location.createExplosion(player, Config.getExplosionArrowYield().toFloat(), true, true)

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
            event.entity.remove()
        }, 1)
    }

    override fun getItemId() = "explosion_arrow"
    override fun getParticle() = Particle.DUST

    override fun spawnTrailParticle(arrow: Arrow) {
        arrow.world.spawnParticle(
            Particle.DUST, arrow.location, 2, 0.0, 0.0, 0.0, 0.0,
            Particle.DustOptions(Color.fromRGB(60, 60, 60), 1.2f)
        )
    }

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta

        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("explosion.title"))
        meta.color = Color.fromRGB(255, 0 ,0)
    }

    fun init() {}

    override fun getResourcePackData() = ResourcePackData(
        "textures/explosion_arrow.png"
    )
}