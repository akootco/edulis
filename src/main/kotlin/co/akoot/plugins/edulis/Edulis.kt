package co.akoot.plugins.edulis

import co.akoot.plugins.bluefox.api.FoxConfig
import co.akoot.plugins.bluefox.api.FoxPlugin
import co.akoot.plugins.edulis.blocks.CookieJar
import co.akoot.plugins.edulis.blocks.CookingPot
import co.akoot.plugins.edulis.util.Furniture
import co.akoot.plugins.edulis.blocks.Sink
import co.akoot.plugins.edulis.blocks.cuttingboard.CBListener
import co.akoot.plugins.edulis.commands.*
import co.akoot.plugins.edulis.listeners.*
import co.akoot.plugins.edulis.listeners.tasks.pauseCovid
import co.akoot.plugins.edulis.util.Schematics.registerSchematics
import co.akoot.plugins.edulis.util.Util.loadItems
import co.akoot.plugins.edulis.util.Util.registerEdulisRecipes
import co.akoot.plugins.edulis.util.brewery.BrewEvents
import co.akoot.plugins.edulis.util.brewery.DrinksCommand
import co.akoot.plugins.plushies.Plushies.Companion.tradeSource
import co.akoot.plugins.plushies.api.interactable.Interactables
import co.akoot.plugins.plushies.util.Recipes.recipePdcKeys
import net.kyori.adventure.text.logger.slf4j.ComponentLogger.logger
import org.bukkit.Bukkit
import org.bukkit.NamespacedKey
import org.bukkit.plugin.Plugin

class Edulis : FoxPlugin("edulis") {

    companion object {
        lateinit var instance: Edulis
        lateinit var traderConfig: FoxConfig
        lateinit var smokerConfig: FoxConfig
        lateinit var itemConfig: FoxConfig
        lateinit var cakeConfig: FoxConfig
        lateinit var mobDropConfig: FoxConfig
        lateinit var craftingConfig: FoxConfig
        lateinit var overlayConfig: FoxConfig
        lateinit var leafConfig: FoxConfig
        lateinit var smithConfig: FoxConfig
        lateinit var brewConfig: FoxConfig

        fun key(key: String): NamespacedKey {
            return NamespacedKey("edulis", key)
        }

        val foodKey = key("food")

        val log = logger("Edulis")
        fun checkPlugin(name: String): Plugin? = Bukkit.getPluginManager().getPlugin(name)
        fun pluginEnabled(name: String): Boolean = checkPlugin(name)?.isEnabled == true
    }

    override fun load() {
        instance = this
        logger.info("hello!!!!!!!!")

        loadItems()
        registerEdulisRecipes()
        registerSchematics()

        Furniture.load(this)

        Interactables.register(CookingPot)
        Interactables.register(CookieJar)
        Interactables.register(Sink)

        recipePdcKeys += foodKey
        tradeSource.add(traderConfig)
    }

    override fun unload() {
        server.onlinePlayers.forEach { player ->
            pauseCovid(player)
        }
        logger.info("goodbye!!!!!!!!")
    }

    override fun registerCommands() {
        registerCommand(FoodCommand(this))
        registerCommand(CovidCommand(this))
        registerCommand(InfectCommand(this))
        registerCommand(CureCommand(this))
        registerCommand(ImmuneCommand(this))
        registerCommand(DrinksCommand(this))
        registerCommand(EdibleCommand(this))
        registerCommand(HungryCommand(this))
    }

    override fun registerConfigs() {
        traderConfig = registerConfig("trades", "data/trades.conf")
        smokerConfig = registerConfig("smoker", "recipes/smoker.conf")
        itemConfig = registerConfig("items", "items/items.conf")
        cakeConfig = registerConfig("cakes", "items/cakes.conf")
        mobDropConfig = registerConfig("mob_drops", "items/mob_drops.conf")
        craftingConfig = registerConfig("crafting", "recipes/crafting.conf")
        overlayConfig = registerConfig("overlay", "data/overlays.conf")
        leafConfig = registerConfig("leafDrop", "data/leaf_drops.conf")
        smithConfig = registerConfig("Smithing Recipes", "recipes/smithing.conf")
        brewConfig = registerConfig("Brew Recipes", "recipes/brew.conf")
    }

    override fun registerEvents() {
        registerEventListener(MobDrops())
        registerEventListener(PlayerEvent(this))
        registerEventListener(PluginEvent())
        registerEventListener(BlockEvent())
        registerEventListener(EntityEvent())
        registerEventListener(CBListener())
        registerEventListener(BrewEvents())
    }
}