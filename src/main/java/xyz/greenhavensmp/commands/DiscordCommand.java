package xyz.greenhavensmp.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.experimental.ExtensionMethod;
import org.bukkit.entity.Player;
import xyz.greenhavensmp.GreenHavenPlugin;
import xyz.greenhavensmp.commands.brigadier_commands.GreenHavenCommand;
import xyz.greenhavensmp.lib.MessageHelper;

@ExtensionMethod(MessageHelper.class)
public class DiscordCommand implements GreenHavenCommand {

    public static LiteralCommandNode<CommandSourceStack> createCommand(final String commandName) {
        return Commands.literal(commandName)
                .executes(ctx -> {
                    if (ctx.getSource().getSender() instanceof Player player) {
                        // send clickable link
                        ctx.getSource().getSender().sendMessage();
                    } else {
                        // send text
                    }
                    return Command.SINGLE_SUCCESS;
                })
                .build();
    }

    @Override
    public void register() {
        GreenHavenPlugin.getInstance().getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS,
                commands ->
                        commands.registrar().register(
                                createCommand("discord"),
                                "Sends the discord link to the player.")
        );
    }

}
