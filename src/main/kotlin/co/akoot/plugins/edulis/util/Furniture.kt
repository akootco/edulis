package co.akoot.plugins.edulis.util

import co.akoot.plugins.bluefox.api.FoxConfig
import co.akoot.plugins.edulis.Edulis
import co.akoot.plugins.plushies.api.interactable.Interactables
import co.akoot.plugins.plushies.coolstuff.ConfigFurniture

object Furniture {
    lateinit var config: FoxConfig

    fun load(plugin: Edulis) {
        config = plugin.registerConfig("furniture")

        config.getKeys().forEach { id ->
            Interactables.register(ConfigFurniture(id, plugin, config))
        }
    }
}