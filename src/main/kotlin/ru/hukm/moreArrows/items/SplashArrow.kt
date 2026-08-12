package ru.hukm.moreArrows.items

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.entity.Arrow
import org.bukkit.entity.EntityType
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.SplashPotion
import org.bukkit.entity.TippedArrow
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.potion.PotionEffect
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main

object SplashArrow : AbstractEffectArrow() {

    override fun getItemId() = "splash_arrow"

    override fun editMeta(meta: ItemMeta) {
        meta as PotionMeta
        meta.setDisplayName(ChatColor.WHITE.toString() + Locale.getMessage("splash_arrow.title"))
    }

    override fun hit(event: ProjectileHitEvent) {
        val arrow = event.entity as Arrow
        val location = arrow.location
        val effect = arrow.customEffects[0]

        spawnPotion(location, effect, EntityType.SPLASH_POTION)

        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable { arrow.remove() }, 1)
    }

    fun init() {}
}
