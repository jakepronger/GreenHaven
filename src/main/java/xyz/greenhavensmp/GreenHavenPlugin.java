package xyz.greenhavensmp;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.greenhavensmp.commands.brigadier_commands.GreenHavenCommand;
import xyz.greenhavensmp.commands.lib.PackageScanner;
import xyz.greenhavensmp.managers.ConfigManager;

import java.util.List;

public class GreenHavenPlugin extends JavaPlugin {

    @Getter
    private static GreenHavenPlugin instance;

    @Getter
    private static ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;
        configManager = new ConfigManager(instance);
        try {
            registerCommands();
            registerEvents();
        } catch (ReflectiveOperationException e) {
            getLogger().severe("Failed to load commands or events.");
            throw new RuntimeException(e);
        }
        getLogger().info("&aEnabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("&cDisabled");
    }

    private void registerCommands() throws ReflectiveOperationException {
        List<Class<?>> classes = PackageScanner.scanPackage("xyz.greenhavensmp.commands");

        for (Class<?> clazz : classes) {
            if (!GreenHavenCommand.class.isAssignableFrom(clazz) || GreenHavenCommand.class.equals(clazz))
                continue;

            GreenHavenCommand command = (GreenHavenCommand) clazz.getConstructor().newInstance();
            command.register();
        }
    }

    private void registerEvents() throws ReflectiveOperationException {
        List<Class<?>> classes = PackageScanner.scanPackage("xyz.greenhavensmp.listeners");

        for (Class<?> clazz : classes) {
            if (!Listener.class.isAssignableFrom(clazz))
                continue;

            final Listener listener = (Listener) clazz.getConstructor().newInstance();
            Bukkit.getPluginManager().registerEvents(listener, this);
        }
    }
}