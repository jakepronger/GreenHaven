package xyz.greenhavensmp.commands.brigadier_commands;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;

public interface GreenHavenCommand {
    default boolean isStaffCommand() {
        return false;
    }

    static boolean hasPermission(CommandSourceStack source) {
        return true;
    }

    void register();

    static LiteralCommandNode<CommandSourceStack> createCommand(final String commandName) {
        throw new UnsupportedOperationException("Must be implemented in final class.");
    }
}
