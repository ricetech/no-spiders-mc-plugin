package ca.ricetech.nospiders.util

import ca.ricetech.nospiders.NoSpidersPlugin
import org.bukkit.Art
import org.bukkit.Chunk
import org.bukkit.block.CreatureSpawner
import org.bukkit.entity.Entity
import org.bukkit.entity.Painting

data class ReplacedCounts(val spawners: Int, val paintings: Int)

object WorldScanner {
    const val SCAN_WORLD_CONFIG_PATH = "scan-whole-world-on-load"
    fun scanWorlds(plugin: NoSpidersPlugin) {
        plugin.logger.info("Running initial world scan...")
        var spawnersReplaced = 0
        var paintingsReplaced = 0

        plugin.server.worlds.forEach { world ->
            world.loadedChunks.forEach { chunk ->
                val (spawnersInChunk) = scanChunk(chunk)
                spawnersReplaced += spawnersInChunk
            }
            paintingsReplaced += scanPaintings(world.entities)
        }

        if (plugin.config.getBoolean(SCAN_WORLD_CONFIG_PATH, true)) {
            plugin.config.set(SCAN_WORLD_CONFIG_PATH, false)
            plugin.saveConfig()
            plugin.logger.info("Config option $SCAN_WORLD_CONFIG_PATH changed to false")
        }

        plugin.logger.info(
            "Scan complete. Replaced $spawnersReplaced spawner${if (spawnersReplaced == 1) "" else "s"}" +
                    " and $paintingsReplaced painting${if (paintingsReplaced == 1) "" else "s"}."
        )
    }

    fun scanChunk(chunk: Chunk, replacePaintings: Boolean = false): ReplacedCounts {
        var spawnersReplaced = 0
        var paintingsReplaced = 0
        chunk.tileEntities.filterIsInstance<CreatureSpawner>()
            .filter { spawner -> spawner.spawnedType in SpiderUtils.SPIDER_ENTITY_TYPES }
            .forEach {
                SpiderUtils.replaceSpiderSpawner(it.block)
                spawnersReplaced++
            }
        if (replacePaintings) {
            paintingsReplaced += scanPaintings(chunk.entities.toList())
        }
        return ReplacedCounts(spawnersReplaced, paintingsReplaced)
    }

    fun scanPaintings(entities: Iterable<Entity>): Int {
        var paintingsReplaced = 0
        entities.filterIsInstance<Painting>()
            .filter { painting -> painting.art == Art.CREEBET }
            .forEach { painting ->
                painting.art = SpiderUtils.CREEBET_REPLACEMENTS.random()
                paintingsReplaced++
            }
        return paintingsReplaced
    }
}