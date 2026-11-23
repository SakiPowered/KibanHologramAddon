package gg.saki.kibanHologramAddon.menu;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.Entity;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.type.paginated.type.BoxMenu;
import gg.saki.kibanHologramAddon.menu.button.HologramButton;
import gg.saki.kibanHologramAddon.menu.button.HologramCreateButton;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
public class HologramEditorMenu extends BoxMenu {

    @Override
    public String getTitle(Player player) {
        return "Holograms";
    }

    @Override
    public Map<Integer, Button> getStaticButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(4, new HologramCreateButton());

        return toReturn;
    }

    @Override
    public Map<Integer, Button> getPagedButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        for (Entity entity : Kiban.getInstance().getModule(EntityModule.class).getAllEntities()) {
            if (!entity.isPersistent()) {
                continue;
            }

            if (!(entity instanceof Hologram)) {
                continue;
            }

            toReturn.put(toReturn.size(), new HologramButton((Hologram) entity));
        }

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }
}
