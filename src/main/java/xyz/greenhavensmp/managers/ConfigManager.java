package xyz.greenhavensmp.managers;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import xyz.greenhavensmp.GreenHavenPlugin;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.logging.Logger;

public class ConfigManager {

    private final GreenHavenPlugin plugin;
    private final Logger log;
    private final FileConfiguration config;
    private final HashMap<String, Object> values;

    public ConfigManager(GreenHavenPlugin plugin) {
        this.plugin = plugin;
        this.log = plugin.getLogger();
        this.config = plugin.getConfig();
        values = new HashMap<>();
        load();
    }

    /**
     * Loads config.yml and variables into memory
     */
    private void load() {

        plugin.saveDefaultConfig();
        plugin.reloadConfig();


        // dynamically load config and set all value pairs in ahasmap
        ConfigurationSection cs = config.getConfigurationSection("");
        if (cs == null) return;

        for (String key : cs.getKeys(false)) {
            Object value = cs.get(key);
            String fullPath = path.isEmpty() ? key : path + "." + key;
            if (value instanceof ConfigurationSection) {
                this.accept((ConfigurationSection) value, fullPath);
            } else {
                values.put(fullPath, value);
            }
        }
    }

    // load specific path?
    private void loadPath(String path) {

    }

    @Nullable
    public <T> T getValue(String path, Class<T> type) {
        Object value = values.get(path);

        if (value == null) {
            // attempt to try load it from config
            loadPath(path);
        }

        if (type.isInstance(value)) {
            return type.cast(value);
        }

        log.warning("&cError getting string using path: " + path);
        return null;
    }

}
