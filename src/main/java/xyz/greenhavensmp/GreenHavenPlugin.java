package xyz.greenhavensmp;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class GreenHavenPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        Bukkit.getConsoleSender().sendMessage("&aTESTING ON ENABLE");
    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage("&cTESTING ON DISABLE");
    }
}