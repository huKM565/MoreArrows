package ru.hukm.moreArrows

import ru.hukm.effectiveSpigot.language.EffectiveLocale

object Locale : EffectiveLocale() {
    override fun getPlugin() = Main.instance
}
