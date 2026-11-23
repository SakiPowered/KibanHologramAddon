package gg.saki.kibanHologramAddon.menu.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanHologramAddon.menu.HologramMenu;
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
public class HologramButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Type: <white>Hologram");
        lore.add("<gray>Lines: <white>" + this.hologram.getLines().size());
        lore.add("<gray>First: <white>" + this.getFirstLine());
        lore.add("");
        lore.add("<yellow>Click <gray>to edit.");

        return ItemBuilder.of(Material.OAK_SIGN)
                .name("<aqua><bold>" + this.hologram.getName())
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new HologramMenu(this.hologram).open(player);
    }

    private String getFirstLine() {
        if (this.hologram.getLines().isEmpty()) {
            return "<gray>(empty)";
        }

        HologramLine line = this.hologram.getLines().getFirst();

        if (line instanceof HologramTextLine) {
            return ((HologramTextLine) line).getText();
        }

        return "<white>[item]";
    }
}
