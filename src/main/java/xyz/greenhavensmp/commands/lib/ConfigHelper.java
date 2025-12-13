package xyz.greenhavensmp.commands.lib;

import net.kyori.adventure.text.TextComponent;
import org.bukkit.configuration.file.FileConfiguration;
import xyz.greenhavensmp.GreenHavenPlugin;

import java.util.logging.Logger;

public class ConfigHelper {

    private final GreenHavenPlugin plugin;
    private final FileConfiguration config;
    private final Logger log;

    public ConfigHelper(GreenHavenPlugin plugin) {
        this.plugin = plugin;
        config = plugin.getConfig();
        log = plugin.getLogger();
        load();
    }

    /**
     * Saves config if not present and reloads it
     */
    private void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
    }

}
