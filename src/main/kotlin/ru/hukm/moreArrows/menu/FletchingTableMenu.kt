package ru.hukm.moreArrows.menu

import net.md_5.bungee.api.ChatColor
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.event.inventory.ClickType
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.plugin.java.JavaPlugin
import ru.hukm.effectiveSpigot.minecraft.interfaces.EffectiveAbstractInteract
import ru.hukm.effectiveSpigot.minecraft.items.EffectiveItems
import ru.hukm.effectiveSpigot.minecraft.menu.EffectiveTextureMenu
import ru.hukm.effectiveSpigot.minecraft.resourcepack.EffectiveGlyph
import ru.hukm.effectiveSpigot.minecraft.utils.EffectiveInventoryUtils
import ru.hukm.moreArrows.Locale
import ru.hukm.moreArrows.Main
import ru.hukm.moreArrows.items.*

object FletchingTableMenu : EffectiveTextureMenu() {
    private val FREE_SLOT_INDICES = listOf(10, 11, 12, 19, 20, 21, 28, 29, 30)
    private const val OUTPUT_SLOT = 25

    private data class RecipeResult(
        val output: ItemStack,
        val consumed: Map<Material, Int>,
        val returnBucket: Boolean = false
    )

    override fun getTextureGlyph() = EffectiveGlyph(
        "textures/fletching_menu.png",
        107,
        13
    )

    override fun getNamespacedData(): Pair<JavaPlugin, String> = Main.instance to "fletching_table"
    override fun getFreeSlotSymbol() = 'F'
    override fun getSlotsCount() = null

    override fun getPattern() = listOf(
        "NNNNNNNNN",
        "NFFFNNNNN",
        "NFFFNNNON",
        "NFFFNNNNN",
        "NNNNNNNNN"
    )

    override fun getSymbolsToItems(): Map<Char, SlotData> = mapOf(
        'N' to SlotData(EffectiveItems.EMPTY(), emptyList()),
        'O' to SlotData(EffectiveItems.EMPTY(), listOf(
            ClickData(ClickType.LEFT, ClickType.RIGHT, callback = ::craftOnce),
            ClickData(ClickType.SHIFT_LEFT, ClickType.SHIFT_RIGHT, callback = ::craftAll)
        ))
    )

    override fun onSlotChanged(player: Player, slot: Int, item: ItemStack?, wasPlaced: Boolean) {
        Bukkit.getScheduler().runTaskLater(Main.instance, Runnable {
            val inventory = player.openInventory.topInventory
            inventory.setItem(OUTPUT_SLOT, calculateRecipe(inventory)?.output ?: EffectiveItems.EMPTY())
        }, 1L)
    }

    override fun getTitle() = ChatColor.DARK_GRAY.toString() + Locale.getMessage("menu.title")

    private fun craftAll(player: Player) {
        var crafted = false
        while (true) {
            val inventory = player.openInventory.topInventory
            val recipe = calculateRecipe(inventory) ?: break

            crafted = true
            craft(player, recipe)
        }

        if (crafted) player.playSound(player.location, Sound.ENTITY_VILLAGER_WORK_FLETCHER, 1f, 1f)
    }

    private fun craftOnce(player: Player) {
        val inventory = player.openInventory.topInventory
        val recipe = calculateRecipe(inventory) ?: return

        craft(player, recipe)

        player.playSound(player.location, Sound.ENTITY_VILLAGER_WORK_FLETCHER, 1f, 1f)
    }

    private fun craft(player: Player, recipe: RecipeResult) {
        val inventory = player.openInventory.topInventory
        consumeItems(inventory, recipe.consumed)

        EffectiveInventoryUtils.giveItem(recipe.output, player)

        if (recipe.returnBucket) {
            EffectiveInventoryUtils.giveItem(ItemStack(Material.BUCKET), player)
        }

        inventory.setItem(OUTPUT_SLOT, calculateRecipe(inventory)?.output ?: EffectiveItems.EMPTY())
    }

    private fun calculateRecipe(inventory: Inventory): RecipeResult? {
        val slots = FREE_SLOT_INDICES.mapNotNull {
            inventory.getItem(it)?.takeIf { i -> i.type != Material.AIR }
        }
        if (slots.isEmpty()) return null

        val counts = slots.groupBy { it.type }.mapValues { (_, s) -> s.sumOf { it.amount } }
        if (counts.size != 2) return null

        val arrowCount = counts[Material.ARROW] ?: 0
        if (arrowCount < 1) return null

        // Рецепты кастомных стрел: 1 стрела + 1 особый предмет
        when {
            (counts[Material.TNT] ?: 0) >= 1 -> return RecipeResult(
                ExplosionArrow.createItemStack(),
                mapOf(Material.ARROW to 1, Material.TNT to 1)
            )
            (counts[Material.WATER_BUCKET] ?: 0) >= 1 -> return RecipeResult(
                WaterArrow.createItemStack(),
                mapOf(Material.ARROW to 1, Material.WATER_BUCKET to 1),
                returnBucket = true
            )
            (counts[Material.LAVA_BUCKET] ?: 0) >= 1 -> return RecipeResult(
                LavaArrow.createItemStack(),
                mapOf(Material.ARROW to 1, Material.LAVA_BUCKET to 1),
                returnBucket = true
            )
            (counts[Material.TORCH] ?: 0) >= 1 -> return RecipeResult(
                TorchArrow.createItemStack(),
                mapOf(Material.ARROW to 1, Material.TORCH to 1)
            )
        }

        // Рецепты зелейных стрел: 8 стрел + 1 зелье
        if (arrowCount < 8) return null

        val potionItem = slots.firstOrNull {
            it.type == Material.POTION ||
            it.type == Material.SPLASH_POTION ||
            it.type == Material.LINGERING_POTION
        } ?: return null

        val output = when (potionItem.type) {
            Material.POTION -> createTippedArrows(potionItem, 8)
            Material.SPLASH_POTION -> SplashArrow.createWithEffects(potionItem, 8)
            Material.LINGERING_POTION -> CloudArrow.createWithEffects(potionItem, 8)
            else -> return null
        }
        return RecipeResult(output, mapOf(Material.ARROW to 8, potionItem.type to 1))
    }

    private fun consumeItems(inventory: Inventory, toConsume: Map<Material, Int>) {
        for ((material, needed) in toConsume) {
            var remaining = needed
            while (remaining > 0) {
                var tookAny = false
                for (slot in FREE_SLOT_INDICES) {
                    if (remaining <= 0) break
                    val item = inventory.getItem(slot)?.takeIf { it.type == material } ?: continue
                    val newAmount = item.amount - 1
                    remaining--
                    inventory.setItem(slot, if (newAmount <= 0) null else item.clone().also { it.amount = newAmount })
                    tookAny = true
                }
                if (!tookAny) break
            }
        }
    }

    private fun createTippedArrows(potionItem: ItemStack, count: Int): ItemStack {
        val result = ItemStack(Material.TIPPED_ARROW, count)
        val potionMeta = potionItem.itemMeta as? PotionMeta ?: return result
        val resultMeta = result.itemMeta as? PotionMeta ?: return result

        potionMeta.basePotionType?.let { resultMeta.basePotionType = it }
        potionMeta.customEffects.forEach { resultMeta.addCustomEffect(it, true) }
        potionMeta.color?.let { resultMeta.color = it }

        result.itemMeta = resultMeta
        return result
    }

    fun init() {}
}
