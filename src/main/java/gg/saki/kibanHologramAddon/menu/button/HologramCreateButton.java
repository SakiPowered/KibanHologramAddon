package gg.saki.kibanHologramAddon.menu.button;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
import gg.saki.kibanHologramAddon.menu.HologramMenu;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

/**
 * @author ROH0N
 */
public class HologramCreateButton extends Button {

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.NETHER_STAR).name("<green><bold>Create Hologram").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new InputPrompt(it -> {
            EntityModule module = Kiban.getInstance().getModule(EntityModule.class);

            if (module.getEntityByName(it) != null) {
                ChatUtil.send(player, "<red>An entity with the name <bold>" + it + "</bold><red> already exists.");
                return;
            }

            Hologram hologram = new Hologram(UUID.randomUUID(), it, player.getLocation().clone().add(0.0, 1.3, 0.0), null);

            hologram.setText("<white>" + it);

            module.register(hologram);

            new HologramMenu(hologram).open(player);
        }).withText("<green>Type a name for this hologram!").withRestoreMenu(true).start(player);
    }
}
