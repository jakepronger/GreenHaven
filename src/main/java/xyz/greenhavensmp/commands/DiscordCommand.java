package xyz.greenhavensmp.commands;

import org.bukkit.entity.Player;
import xyz.greenhavensmp.commands.lib.command.CommandInfo;
import xyz.greenhavensmp.commands.lib.command.PluginCommand;
import xyz.greenhavensmp.commands.lib.Text;

@CommandInfo(name = "discord", requiresPlayer = true)
public class DiscordCommand extends PluginCommand {

    @Override
    public void execute(Player p, String label, String[] args) {
        p.sendMessage(Text.format("&a&lDISCORD: &fhttps://discord.greenhavensmp.xyz"));
    }

}
