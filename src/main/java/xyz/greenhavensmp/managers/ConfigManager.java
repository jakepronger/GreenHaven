package xyz.greenhavensmp.managers;

import net.kyori.adventure.text.TextComponent;
import org.bukkit.Sound;
import xyz.greenhavensmp.GreenHavenPlugin;
import xyz.greenhavensmp.commands.lib.Text;

public class ConfigManager {

    private final GreenHavenPlugin plugin;

    public ConfigManager(GreenHavenPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Saves config if not present and reloads it
     */
    public void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
    }

    /**
     * Write config changes to disk
     */
    public void save() {
        plugin.saveConfig();
    }

    /**
     * Sets a value in the plugin config at the specified path.
     * Does NOT save the config automatically.
     *
     * @param path The config path to set
     * @param value The value to set (can be String, Integer, Boolean, etc.)
     */
    public void set(String path, Object value) {
        plugin.getConfig().set(path, value);
    }

    /**
     * Retrieves string from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return string
     */
    public String getString(String path, String def) {

        String value = plugin.getConfig().getString(path);

        if (value == null) {
            plugin.getLogger().warning("&cError getting string using path: " + path);
            plugin.getLogger().info("&cUsing default: " + def);
            return def;
        }

        return value;
    }

    /**
     * Retrieves string from the config if found, then formats it, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return net.kyori.adventure.text.TextComponent
     */
    public TextComponent getStringComponent(String path, String def) {

        String value = plugin.getConfig().getString(path);

        if (value == null) {
            plugin.getLogger().warning("&cError getting string using path: " + path);
            plugin.getLogger().info("&cUsing default: " + def);
            return Text.formatToComponent(def);
        }

        return Text.formatToComponent(value);
    }


    /**
     * Retrieves object from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return object
     */
    public Object get(String path, Object def) {

        Object value = plugin.getConfig().get(path);

        if (value == null) {
            plugin.getLogger().warning("&cError getting object using path: " + path);
            plugin.getLogger().info("&cUsing default: " + def);
            if (def instanceof String) return Text.format(def.toString());
            return def;
        }

        if (value instanceof String) {
            return Text.format(value.toString());
        }

        return value;
    }

    /**
     * Retrieves double from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return double
     */
    public double getDouble(String path, double def) {

        if (get(path, null) == null) {
            plugin.getLogger().warning("&cError getting double using path: " + path);
            plugin.getLogger().info("&cUsing default: " + def);
            return def;
        }

        return plugin.getConfig().getDouble(path, def);
    }

    /**
     * Retrieves int from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return int
     */
    public int getInt(String path, int def) {

        if (get(path, null) == null) {
            plugin.getLogger().warning("&cError getting int using path: " + path);
            plugin.getLogger().info("&cUsing default: " + def);
            return def;
        }

        return plugin.getConfig().getInt(path, def);
    }

    /**
     * Retrieves parsed sound from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return sound
     */
    public Sound getSound(String path, Sound def) {

        try {
            return Sound.valueOf(getString(path, def.name()).toUpperCase());
        } catch (Exception e) {
            plugin.getLogger().warning("&cError getting sound: " + e.getMessage());
        }

        plugin.getLogger().info("&cUsing default: " + def.name());
        return def;
    }

    /**
     * Retrieves boolean from the config if found, else returns default value
     * @param path in config
     * @param def is returned if value isn't found
     * @return boolean
     */
    public boolean getBoolean(String path, boolean def) {
        return plugin.getConfig().getBoolean(path, def);
    }

}
