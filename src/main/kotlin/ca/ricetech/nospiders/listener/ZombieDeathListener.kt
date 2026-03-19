package ca.ricetech.nospiders.listener

import org.bukkit.Material
import org.bukkit.enchantments.Enchantment
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.inventory.ItemStack

class ZombieDeathListener : Listener {
    @EventHandler fun onZombieDeath(event: EntityDeathEvent) {
        if (event.entity.type == EntityType.ZOMBIE) {
            val lootingLevel = event.entity.killer
                ?.inventory
                ?.itemInMainHand
                ?.getEnchantmentLevel(Enchantment.LOOTING)
                ?: 0

            val dropChance = 1.0 - (2.0 / (lootingLevel + 3))
            if (Math.random() < dropChance) {
                val eyeAmount = (1..(2 + lootingLevel)).random()
                event.drops.add(ItemStack(Material.SPIDER_EYE, eyeAmount))
            }
        }
    }
}