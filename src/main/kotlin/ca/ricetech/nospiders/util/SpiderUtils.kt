package ca.ricetech.nospiders.util

import org.bukkit.Art
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.block.Chest
import org.bukkit.entity.EntityType
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack

object SpiderUtils {
    val CREEBET_REPLACEMENTS = listOf(Art.POOL, Art.COURBET, Art.SUNSET, Art.SEA)
    val SPIDER_ENTITY_TYPES = setOf(EntityType.SPIDER, EntityType.CAVE_SPIDER)
    fun replaceSpiderSpawner(block: Block) {
        val rand = java.util.Random()
        block.type = Material.CHEST
        val chest = block.state as Chest
        val inv = chest.blockInventory
        placeItemInChest(ItemStack(Material.STRING, (3..8).random()), inv)
        placeItemInChest(ItemStack(Material.SPIDER_EYE, (1..3).random()), inv)

        if (rand.nextDouble() < 0.4) placeItemInChest(ItemStack(Material.NAME_TAG), inv)
        if (rand.nextDouble() < 0.25) placeItemInChest(ItemStack(Material.SADDLE), inv)
    }

    fun placeItemInChest(item: ItemStack, inv: Inventory) {
        val rand = java.util.Random()
        var slot: Int
        do { slot = rand.nextInt(inv.size) } while (inv.getItem(slot) != null)
        inv.setItem(slot, item)
    }
}