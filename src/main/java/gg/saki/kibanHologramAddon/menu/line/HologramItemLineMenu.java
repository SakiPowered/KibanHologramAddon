package gg.saki.kibanHologramAddon.menu.line;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanHologramAddon.menu.HologramEditorMenu;
import gg.saki.kibanHologramAddon.menu.HologramMenu;
import gg.saki.kibanHologramAddon.menu.line.button.HologramButtonSettingsButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramItemButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramItemTransformButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramMoveLineDownButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramMoveLineUpButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramOffsetButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramRemoveLineButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramRotationButton;
import gg.saki.kibanHologramAddon.menu.line.button.HologramScaleButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class HologramItemLineMenu extends Menu {

    private HologramItemLine line;

    @Override
    public String getTitle(Player player) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return "Item #0";
        }

        return parent.getName() + " item #" + (parent.getLines().indexOf(this.line) + 1);
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new HologramItemButton(this.line));
        toReturn.put(11, new HologramScaleButton(this.line));
        toReturn.put(12, new HologramRotationButton(this.line));
        toReturn.put(13, new HologramItemTransformButton(this.line));
        toReturn.put(14, new HologramOffsetButton(this.line));
        toReturn.put(15, new HologramButtonSettingsButton(this.line));

        toReturn.put(19, new HologramMoveLineUpButton(this.line));
        toReturn.put(20, new HologramRemoveLineButton(this.line));
        toReturn.put(21, new HologramMoveLineDownButton(this.line));

        toReturn.put(31, new BackButton(this.getBackMenu()));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 4;
    }

    private Menu getBackMenu() {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return new HologramEditorMenu();
        }

        return new HologramMenu(parent);
    }
}
