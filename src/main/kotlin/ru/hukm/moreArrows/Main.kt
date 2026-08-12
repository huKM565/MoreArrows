package ru.hukm.moreArrows

import org.bstats.bukkit.Metrics
import org.bukkit.plugin.java.JavaPlugin
import ru.hukm.effectiveSpigot.minecraft.resourcepack.EffectiveResourcepack
import ru.hukm.moreArrows.events.PlayerInteractEvent
import ru.hukm.moreArrows.items.AbstractArrow
import ru.hukm.moreArrows.items.CloudArrow
import ru.hukm.moreArrows.items.ExplosionArrow
import ru.hukm.moreArrows.items.LavaArrow
import ru.hukm.moreArrows.items.SplashArrow
import ru.hukm.moreArrows.items.TorchArrow
import ru.hukm.moreArrows.items.WaterArrow
import ru.hukm.moreArrows.menu.FletchingTableMenu

class Main : JavaPlugin() {

    companion object {
        lateinit var instance: Main

        // TODO: зарегистрировать плагин на https://bstats.org и подставить реальный id
        private const val BSTATS_ID = 0
    }

    override fun onEnable() {
        instance = this

        Metrics(this, BSTATS_ID)

        Config.init()

        AbstractArrow.registerEvents()
        server.pluginManager.registerEvents(PlayerInteractEvent(), this)

        ExplosionArrow.init()
        WaterArrow.init()
        LavaArrow.init()
        TorchArrow.init()
        SplashArrow.init()
        CloudArrow.init()
        FletchingTableMenu.init()

        EffectiveResourcepack.addServerResourcepack(this, "", "")
    }
}
