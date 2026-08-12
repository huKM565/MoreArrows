package ru.hukm.moreArrows.items

import org.bukkit.Particle
import org.bukkit.Material
import org.bukkit.entity.Arrow
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.entity.ProjectileLaunchEvent
import org.bukkit.scheduler.BukkitRunnable
import ru.hukm.effectiveSpigot.minecraft.items.EffectiveItem
import ru.hukm.moreArrows.Main

abstract class AbstractArrow : EffectiveItem() {
    companion object {
        val arrows = arrayListOf<AbstractArrow>()

        fun registerEvents() {
            Main.instance.server.pluginManager.registerEvents(Events(), Main.instance)
        }
    }

    override fun getNamespacedData() = Main.instance to getItemId()
    override fun getMaterial() = Material.TIPPED_ARROW

    abstract fun hit(event: ProjectileHitEvent)
    abstract fun getItemId(): String
    abstract fun getParticle(): Particle?

    open fun spawnTrailParticle(arrow: Arrow) {
        if (getParticle() == null) return
        arrow.world.spawnParticle(getParticle()!!, arrow.location, 1, 0.0, 0.0, 0.0, 0.0)
    }

    init {
        arrows.add(this)
    }

    class Events : Listener {
        @EventHandler
        fun onProjectileLaunch(event: ProjectileLaunchEvent) {
            val projectile = event.entity
            if (projectile !is Arrow) return

            val namespacedKey = getNamespacedKeyByItem(projectile.itemStack) ?: return
            val arrowClass = arrows.find { it.getNamespacedName() == namespacedKey } ?: return

            object : BukkitRunnable() {
                override fun run() {
                    if (!projectile.isValid || projectile.isOnGround) {
                        cancel()
                        return
                    }
                    arrowClass.spawnTrailParticle(projectile)
                }
            }.runTaskTimer(Main.instance, 2L, 1L)
        }

        @EventHandler
        fun onProjectileHit(event: ProjectileHitEvent) {
            val projectile = event.entity
            if (projectile !is Arrow) return

            val namespacedKey = getNamespacedKeyByItem(projectile.itemStack) ?: return
            val arrowClass = arrows.find { it.getNamespacedName() == namespacedKey } ?: return
            arrowClass.hit(event)
        }
    }
}
