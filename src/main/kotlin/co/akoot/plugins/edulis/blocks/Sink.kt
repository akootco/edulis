package co.akoot.plugins.edulis.blocks

import co.akoot.plugins.edulis.Edulis
import co.akoot.plugins.edulis.util.Furniture
import co.akoot.plugins.plushies.coolstuff.ConfigFurniture
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.PotionContents
import org.bukkit.Material
import org.bukkit.entity.Entity
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionType

object Sink : ConfigFurniture("sink", Edulis.instance, Furniture.config) {

    override fun interact(entity: Entity, player: Player) {
        val item = player.inventory.itemInMainHand

        when (item.type) {
            Material.BUCKET -> {
                player.give(ItemStack.of(Material.WATER_BUCKET))
                player.world.playSound(player.location, "item.bucket.fill", 1f, 1f)
            }

            Material.GLASS_BOTTLE -> {
                player.give(
                    ItemStack.of(Material.POTION).apply {
                        setData(
                            DataComponentTypes.POTION_CONTENTS,
                            PotionContents.potionContents()
                                .potion(PotionType.WATER)
                                .build()
                        )
                    }
                )
                player.world.playSound(player.location, "item.bottle.fill", 1f, 1f)
            }

            else -> return
        }

        item.amount--
    }
}