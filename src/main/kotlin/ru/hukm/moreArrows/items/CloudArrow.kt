package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.entity.AreaEffectCloud
import org.bukkit.entity.Arrow
import org.bukkit.entity.EntityType
import org.bukkit.entity.TippedArrow
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.potion.PotionEffect
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object CloudArrow : AbstractEffectArrow() {

    override fun getItemId() = "cloud_arrow"

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta
        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("cloud_arrow.title"))
    }

    override fun hit(event: ProjectileHitEvent) {
        val arrow = event.entity as Arrow
        val location = arrow.location
        val effect = arrow.customEffects[0]

        val cloud = location.world?.spawnEntity(location, EntityType.AREA_EFFECT_CLOUD) as AreaEffectCloud

        val cloudDuration = effect.duration / 16
        val cloudRadius = 1.0f

        cloud.radius = cloudRadius
        cloud.radiusOnUse = 0.0f
        cloud.radiusPerTick = -cloudRadius / cloudDuration
        cloud.waitTime = 0
        cloud.duration = cloudDuration

        cloud.addCustomEffect(PotionEffect(effect.type, cloudDuration, effect.amplifier), true)

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable { arrow.remove() }, 1)
    }

    fun init() {}
}
