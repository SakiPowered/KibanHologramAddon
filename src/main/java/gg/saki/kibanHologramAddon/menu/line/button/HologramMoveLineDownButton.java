package gg.saki.kibanHologramAddon.menu.line.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanHologramAddon.menu.line.HologramItemLineMenu;
import gg.saki.kibanHologramAddon.menu.line.HologramTextLineMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class HologramMoveLineDownButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.ARROW)
                .name("<green><bold>Move Down")
                .lore("<gray>Moves this line down one slot.")
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return;
        }

        parent.moveLine(parent.getLines().indexOf(this.line), 1);

        (this.line instanceof HologramItemLine ? new HologramItemLineMenu((HologramItemLine) this.line) : new HologramTextLineMenu((HologramTextLine) this.line)).open(player);
    }
}
