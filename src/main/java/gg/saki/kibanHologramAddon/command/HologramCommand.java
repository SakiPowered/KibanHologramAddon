package gg.saki.kibanHologramAddon.command;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.command.data.command.Command;
import gg.saki.kiban.command.data.parameter.Parameter;
import gg.saki.kiban.entity.Entity;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.EntityVisibility;
import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.scoreboard.adapter.ScoreboardAdapter;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kibanHologramAddon.menu.HologramEditorMenu;
import gg.saki.kibanHologramAddon.menu.HologramMenu;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

/**
 * @author ROH0N
 */
public class HologramCommand {

    @Command(names = {"hologram editor", "holo editor"}, permission = "kiban.command.hologram.editor")
    public static void executeEditor(Player player) {
        new HologramEditorMenu().open(player);
    }

    @Command(names = {"hologram create", "holo create"}, permission = "kiban.command.hologram.create")
    public static void executeCreate(Player player, @Parameter(name = "id") String id, @Parameter(name = "text", wildcard = true) String text) {
        if (Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id) != null) {
            ChatUtil.send(player, "<red>An entity with the name <bold>" + id + "</bold><red> already exists.");
            return;
        }

        Hologram hologram = new Hologram(UUID.randomUUID(), id, player.getLocation().clone().add(0.0, 1.3, 0.0), null);

        hologram.setText(text);

        Kiban.getInstance().getModule(EntityModule.class).register(hologram);

        new HologramMenu(hologram).open(player);

        ChatUtil.send(player, "<gold>Created hologram <white>" + id + "<gold>.");
    }

    @Command(names = {"hologram edit", "holo edit"}, permission = "kiban.command.hologram.edit")
    public static void executeEdit(Player player, @Parameter(name = "id") String id) {
        Entity entity = Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (!(entity instanceof Hologram)) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        new HologramMenu((Hologram) entity).open(player);
    }

    @Command(names = {"hologram addline", "holo addline"}, permission = "kiban.command.hologram.addline")
    public static void executeAddLine(Player player, @Parameter(name = "id") String id, @Parameter(name = "text", wildcard = true) String text) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        hologram.addText(text);

        ChatUtil.send(player, "<gold>Added new line to hologram <white>" + id + "<gold>.");
    }

    @Command(names = {"hologram additem", "holo additem"}, permission = "kiban.command.hologram.additem")
    public static void executeAddItem(Player player, @Parameter(name = "id") String id) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        hologram.addItem(player.getInventory().getItemInMainHand());

        ChatUtil.send(player, "<gold>Added new line to hologram <white>" + id + "<gold>.");
    }

    @Command(names = {"hologram delete", "holo delete", "hologram remove", "holo remove"}, permission = "kiban.command.hologram.delete")
    public static void executeDelete(Player player, @Parameter(name = "id") String id) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        hologram.sendToAll(hologram::sendDestroyPacket);

        hologram.flagForSave();

        Kiban.getInstance().getModule(EntityModule.class).destroy(hologram);

        ChatUtil.send(player, "<gold>Deleted hologram <white>" + id + "<gold>.");
    }

    @Command(names = {"hologram list", "holo list"}, permission = "kiban.command.hologram.list")
    public static void executeList(Player player) {
        List<Entity> holograms = Kiban.getInstance().getModule(EntityModule.class).getAllEntities().stream().filter(it -> it instanceof Hologram).toList();

        if (holograms.isEmpty()) {
            ChatUtil.send(player, "<red>There are no holograms.");
            return;
        }

        ChatUtil.send(player, ScoreboardAdapter.BAR);

        for (Entity hologram : holograms) {
            ChatUtil.send(player, "<gray>-> <white>" + hologram.getName());
        }

        ChatUtil.send(player, ScoreboardAdapter.BAR);
    }

    @Command(names = {"hologram movehere", "holo movehere", "hologram move", "holo move"}, permission = "kiban.command.hologram.move")
    public static void executeMove(Player player, @Parameter(name = "id") String id) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        if (player.getInventory().firstEmpty() == -1) {
            ChatUtil.send(player, "<red>You have no space in your inventory.");
            return;
        }

        player.getInventory().addItem(hologram.getMoveItem());
        player.closeInventory();

        hologram.updateVisibility(EntityVisibility.HIDDEN);
    }

    @Command(names = {"hologram removeline", "holo removeline"}, permission = "kiban.command.hologram.removeline")
    public static void executeRemoveLine(Player player, @Parameter(name = "id") String id, @Parameter(name = "line") int line) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        if (line > hologram.getLines().size()) {
            ChatUtil.send(player, "<red>This hologram does not have that many lines!");
            return;
        }

        hologram.remove(line);

        hologram.flagForSave();

        ChatUtil.send(player, "<gold>Removed line from hologram <white>" + id + "<gold>.");
    }

    @Command(names = {"hologram setline", "holo setline"}, permission = "kiban.command.hologram.setline")
    public static void executeSetLine(Player player, @Parameter(name = "id") String id, @Parameter(name = "line") int line, @Parameter(name = "text", wildcard = true) String text) {
        Hologram hologram = (Hologram) Kiban.getInstance().getModule(EntityModule.class).getEntityByName(id);

        if (hologram == null) {
            ChatUtil.send(player, "<red>Hologram <bold>" + id + "</bold><red> does not exist!");
            return;
        }

        if (line > hologram.getLines().size()) {
            ChatUtil.send(player, "<red>This hologram does not have that many lines!");
            return;
        }

        hologram.setText(line, text);

        hologram.flagForSave();

        ChatUtil.send(player, "<gold>Set line for hologram <white>" + id + "<gold>.");
    }
}
