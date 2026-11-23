package gg.saki.kibanHologramAddon;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.command.CommandModule;
import gg.saki.kibanHologramAddon.command.HologramCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class KibanHologramAddon extends JavaPlugin {

    @Override
    public void onEnable() {
        Kiban.getInstance().getModule(CommandModule.class).registerClass(HologramCommand.class);
    }

    @Override
    public void onDisable() {

    }
}
