package ru.hukm.moreArrows

import ru.hukm.effectiveSpigot.config.EffectiveConfig

object Config : EffectiveConfig() {
    override fun getFileName() = "config.yml"
    override fun getInstance() = Main.instance

    fun getExplosionArrowYield() = config.getDouble("explosion-arrow-yield", 1.5)
}