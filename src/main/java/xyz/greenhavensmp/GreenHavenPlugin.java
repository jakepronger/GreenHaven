package xyz.greenhavensmp;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.greenhavensmp.listeners.EndListener;

public class GreenHavenPlugin extends JavaPlugin {

    public GreenHavenPlugin plugin;

    @Override
    public void onEnable() {
        plugin = this;
        Bukkit.getConsoleSender().sendMessage("&aTESTING ON ENABLE");
    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage("&cTESTING ON DISABLE");
    }

    private void registerEvents() {
        PluginManager pm = plugin.getServer().getPluginManager();
        pm.registerEvents(new EndListener(), plugin);
    }

    private void registerCommands() {

    }

    public boolean registerCommand(PluginCommand pluginCommand, TabCompleter tabCompleter) {

        //PluginCommand command = lib.plugin.getCommand(pluginCommand.getCommandInfo().name());
        //if (command == null) {
        //    lib.getLogger().error("&cFailed to register command: " + pluginCommand.getCommandInfo().name());
        //    return false;
        //}

        //command.setExecutor(pluginCommand);
        //command.setTabCompleter(tabCompleter);

        return true;
    }
}