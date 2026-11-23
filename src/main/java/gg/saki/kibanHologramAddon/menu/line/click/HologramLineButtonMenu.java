package gg.saki.kibanHologramAddon.menu.line.click;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanHologramAddon.menu.line.HologramItemLineMenu;
import gg.saki.kibanHologramAddon.menu.line.HologramTextLineMenu;
import gg.saki.kibanHologramAddon.menu.line.click.button.HologramClickCommandsButton;
import gg.saki.kibanHologramAddon.menu.line.click.button.HologramClickableButton;
import gg.saki.kibanHologramAddon.menu.line.click.button.HologramGrowOnHoverButton;
import gg.saki.kibanHologramAddon.menu.line.click.button.HologramHoverScaleButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class HologramLineButtonMenu extends Menu {

    private HologramLine line;

    @Override
    public String getTitle(Player player) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return "Line #0 Button";
        }

        return parent.getName() + " #" + (parent.getLines().indexOf(this.line) + 1) + " Button";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(11, new HologramClickableButton(this.line));
        toReturn.put(12, new HologramClickCommandsButton(this, this.line));
        toReturn.put(14, new HologramGrowOnHoverButton(this.line));
        toReturn.put(15, new HologramHoverScaleButton(this.line));

        toReturn.put(22, new BackButton(this.line instanceof HologramItemLine ? new HologramItemLineMenu((HologramItemLine) this.line) : new HologramTextLineMenu((HologramTextLine) this.line)));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 3;
    }
}
