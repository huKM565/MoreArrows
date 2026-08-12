package ru.hukm.moreArrows.events

import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import ru.hukm.moreArrows.menu.FletchingTableMenu

class PlayerInteractEvent : Listener {

    @EventHandler
    fun onPlayerInteractEvent(event: PlayerInteractEvent) {
        val player = event.player
        if (player.isSneaking) return
        if (event.action != Action.RIGHT_CLICK_BLOCK) return
        if (event.hand != EquipmentSlot.HAND) return

        val block = event.clickedBlock
        if (block?.type != Material.FLETCHING_TABLE) return

        event.isCancelled = true
        player.swingMainHand()
        player.openInventory(FletchingTableMenu.getMenu())
    }
}
