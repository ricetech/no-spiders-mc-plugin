package ca.ricetech.nospiders.listener

import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntitySpawnEvent

class SpiderSpawnListener : Listener {
    @EventHandler
    fun onSpiderSpawn(event: EntitySpawnEvent) {
        if (event.entity.type == EntityType.SPIDER || event.entity.type == EntityType.CAVE_SPIDER) {
            event.isCancelled = true
        }
    }
}