package ca.ricetech.nospiders.listener

import ca.ricetech.nospiders.NoSpidersPlugin
import ca.ricetech.nospiders.util.WorldScanner
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.world.ChunkLoadEvent

class ChunkLoadListener(private val plugin: NoSpidersPlugin) : Listener {
    @EventHandler fun onChunkLoad(event: ChunkLoadEvent) {
        val scanWholeWorld = plugin.config.getBoolean(WorldScanner.SCAN_WORLD_CONFIG_PATH, false)
        val shouldScan = event.isNewChunk || scanWholeWorld
        if (shouldScan) WorldScanner.scanChunk(event.chunk, true)
    }
}