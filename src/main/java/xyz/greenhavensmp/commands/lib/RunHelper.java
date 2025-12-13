package xyz.greenhavensmp.commands.lib;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;
import xyz.greenhavensmp.GreenHavenPlugin;

public class RunHelper {

    private static final GreenHavenPlugin PLUGIN = GreenHavenPlugin.getInstance();

    /**
     * Runs a task synchronously on the main server thread.
     * @param runnable the task to run
     */
    public static BukkitTask runSync(@NotNull Runnable runnable) {
        return Bukkit.getScheduler().runTask(PLUGIN, runnable);
    }

    /**
     * Runs a task asynchronously on a separate thread.
     * @param runnable the task to run
     */
    public static BukkitTask runAsync(@NotNull Runnable runnable) {
        return Bukkit.getScheduler().runTaskAsynchronously(PLUGIN, runnable);
    }

    /**
     * Runs a task synchronously after a specified delay.
     * @param runnable the task to run
     * @param delay the delay in ticks before running the task
     */
    public static BukkitTask runSyncDelayed(@NotNull Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLater(PLUGIN, runnable, delay);
    }

    /**
     * Runs a task asynchronously after a specified delay.
     * @param runnable the task to run
     * @param delay the delay in ticks before running the task
     */
    public static BukkitTask runAsyncDelayed(@NotNull Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLaterAsynchronously(PLUGIN, runnable, delay);
    }
}
