package ru.hukm.moreArrows.items

import org.bukkit.Location
import org.bukkit.entity.EntityType
import org.bukkit.entity.SplashPotion
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.potion.PotionEffect

abstract class AbstractEffectArrow : AbstractArrow() {

    companion object {
        fun spawnPotion(location: Location, effect: PotionEffect, type: EntityType) {
            val potion = location.world?.spawnEntity(location, type) as SplashPotion
            val meta = potion.potionMeta

            meta.color = effect.color
            meta.addCustomEffect(PotionEffect(effect.type, effect.duration / 8, effect.amplifier), true)

            potion.potionMeta = meta

            potion.splash()

        }
    }

    fun createWithEffects(potionItem: ItemStack, count: Int): ItemStack {
        val base = createItemStack(count)
        val potionMeta = potionItem.itemMeta as? PotionMeta ?: return base
        val meta = base.itemMeta as? PotionMeta ?: return base

        potionMeta.allEffects.distinctBy { it.type }.forEach {
            meta.addCustomEffect(PotionEffect(it.type, it.duration, it.amplifier), true)
        }

        meta.color = potionMeta.allEffects.first().color
        base.itemMeta = meta

        return base
    }

    override fun getParticle() = null
}