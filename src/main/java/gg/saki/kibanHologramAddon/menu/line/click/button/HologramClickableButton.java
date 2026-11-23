package gg.saki.kibanHologramAddon.menu.line.click.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanHologramAddon.menu.line.click.HologramLineButtonMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class HologramClickableButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.line.isClickable() ? "<green>On" : "<red>Off"));
        lore.add("");
        lore.add("<gray>When on, players can left or right");
        lore.add("<gray>click this line to run its commands.");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(Material.LEVER)
                .name("<green><bold>Clickable")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.line.setClickable(!this.line.isClickable());

        new HologramLineButtonMenu(this.line).open(player);
    }
}
