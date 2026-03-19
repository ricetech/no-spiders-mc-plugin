package ca.ricetech.nospiders.listener

import ca.ricetech.nospiders.util.SpiderUtils
import org.bukkit.Art
import org.bukkit.entity.Painting
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.hanging.HangingPlaceEvent

class PaintingPlaceListener : Listener {
    @EventHandler fun onPaintingPlace(event: HangingPlaceEvent) {
        val painting = event.entity as? Painting ?: return
        if (painting.art == Art.CREEBET) {
            painting.art = SpiderUtils.CREEBET_REPLACEMENTS.random()
        }
    }
}