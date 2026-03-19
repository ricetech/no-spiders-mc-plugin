package ca.ricetech.nospiders

import ca.ricetech.nospiders.listener.ChunkLoadListener
import ca.ricetech.nospiders.listener.SpiderSpawnListener
import ca.ricetech.nospiders.listener.PaintingPlaceListener
import ca.ricetech.nospiders.listener.SkeletonDeathListener
import ca.ricetech.nospiders.listener.ZombieDeathListener
import ca.ricetech.nospiders.util.WorldScanner
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Tag
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.ShapelessRecipe
import org.bukkit.plugin.java.JavaPlugin

class NoSpidersPlugin : JavaPlugin() {

    override fun onEnable() {
        saveDefaultConfig()

        val manager = server.pluginManager
        manager.registerEvents(ChunkLoadListener(this), this)
        manager.registerEvents(PaintingPlaceListener(), this)
        manager.registerEvents(SkeletonDeathListener(), this)
        manager.registerEvents(SpiderSpawnListener(), this)
        manager.registerEvents(ZombieDeathListener(), this)

        registerRecipes()

        if (config.getBoolean(WorldScanner.SCAN_WORLD_CONFIG_PATH, false)) {
            server.scheduler.runTask(this, Runnable {
                WorldScanner.scanWorlds(this)
            })
            logger.info("Full world scan scheduled")
        }

        logger.info("No Spiders plugin enabled!")
    }

    override fun onDisable() {
        logger.info("No Spiders plugin disabled!")
    }

    private fun registerRecipes() {
        val washWoolRecipe = ShapelessRecipe(
            NamespacedKey(this, "wash_wool"),
            ItemStack(Material.WHITE_WOOL)
        ).apply {
            addIngredient(RecipeChoice.MaterialChoice(Tag.ITEMS_WOOL))
            addIngredient(Material.WATER_BUCKET)
        }
        val woolToStringRecipe = ShapelessRecipe(
            NamespacedKey(this, "wool_to_string"),
            ItemStack(Material.STRING, 4)
        ).apply {
            addIngredient(Material.WHITE_WOOL)
        }
        server.addRecipe(washWoolRecipe)
        server.addRecipe(woolToStringRecipe)
    }
}
