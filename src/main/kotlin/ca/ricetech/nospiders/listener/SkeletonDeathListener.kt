package ca.ricetech.nospiders.listener

import org.bukkit.Material
import org.bukkit.enchantments.Enchantment
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.inventory.ItemStack

class SkeletonDeathListener : Listener {
    @EventHandler
    fun onSkeletonDeath(event: EntityDeathEvent) {
        if (event.entity.type == EntityType.SKELETON) {
            val lootingLevel = event.entity.killer
                ?.inventory
                ?.itemInMainHand
                ?.getEnchantmentLevel(Enchantment.LOOTING)
                ?: 0

            val stringAmount = (0..(3 + lootingLevel)).random()
            if (stringAmount > 0) event.drops.add(ItemStack(Material.STRING, stringAmount))
        }
    }
}