package xyz.greenhavensmp.commands.brigadier_commands;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.entity.Player;

public interface GreenHavenAdminCommand extends GreenHavenStaffCommand {
    static boolean hasPermission(CommandSourceStack source) {
        if (source == null) return false;
        if (!(source.getExecutor() instanceof Player player)) return true;
        return player.hasPermission("group.admin");
    }

}
