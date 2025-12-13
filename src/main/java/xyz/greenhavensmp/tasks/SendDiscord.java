package xyz.greenhavensmp.tasks;

import org.bukkit.command.CommandSender;
import xyz.greenhavensmp.managers.ConfigManager;

public class SendDiscord implements Runnable {

    private final ConfigManager config;
    private final CommandSender sender;

    // todo: formatting as single send component
    private String text;
    private String link;

    public SendDiscord(ConfigManager config, CommandSender sender) {
        this.config = config;
        this.sender = sender;
        load();
    }

    private void load() {
        text = config.getValue("links.discord.text", String.class);
        link = config.getValue("links.discord.link", String.class);
    }

    @Override
    public void run() {
        // todo: send to sender
    }

}
