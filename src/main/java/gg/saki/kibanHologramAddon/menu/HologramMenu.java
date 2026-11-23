package gg.saki.kibanHologramAddon.menu;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanHologramAddon.menu.button.HologramAddItemButton;
import gg.saki.kibanHologramAddon.menu.button.HologramAddLineButton;
import gg.saki.kibanHologramAddon.menu.button.HologramBackgroundButton;
import gg.saki.kibanHologramAddon.menu.button.HologramBillboardButton;
import gg.saki.kibanHologramAddon.menu.button.HologramInteractRangeButton;
import gg.saki.kibanHologramAddon.menu.button.HologramLineEntryButton;
import gg.saki.kibanHologramAddon.menu.button.HologramLineGapButton;
import gg.saki.kibanHologramAddon.menu.button.HologramMoveButton;
import gg.saki.kibanHologramAddon.menu.button.HologramViewRangeButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class HologramMenu extends Menu {

    private static final int[] LINE_SLOTS = {
            10, 11, 12, 13, 14, 15, 16,
            19, 20, 21, 22, 23, 24, 25,
            28, 29, 30, 31, 32, 33, 34,
            37, 38, 39, 40, 41, 42, 43
    };

    private Hologram hologram;

    @Override
    public String getTitle(Player player) {
        return this.hologram.getName();
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(3, new HologramAddLineButton(this.hologram));
        toReturn.put(5, new HologramAddItemButton(this.hologram));

        List<HologramLine> lines = this.hologram.getLines();

        for (int i = 0; i < lines.size(); i++) {
            if (i >= LINE_SLOTS.length) {
                break;
            }

            toReturn.put(LINE_SLOTS[i], new HologramLineEntryButton(i, lines.get(i)));
        }

        toReturn.put(45, new HologramBillboardButton(this.hologram));
        toReturn.put(46, new HologramBackgroundButton(this.hologram));
        toReturn.put(47, new HologramViewRangeButton(this.hologram));
        toReturn.put(48, new HologramLineGapButton(this.hologram));
        toReturn.put(50, new HologramInteractRangeButton(this.hologram));

        if (this.hologram.getParent() == null) {
            toReturn.put(49, new HologramMoveButton(this.hologram));
        }

        toReturn.put(53, new BackButton(new HologramEditorMenu()));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 6;
    }
}
