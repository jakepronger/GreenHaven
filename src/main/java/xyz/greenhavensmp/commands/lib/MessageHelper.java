package xyz.greenhavensmp.commands.lib;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;

public class MessageHelper {

    /**
     * Colors a message using the '&' character for color codes.
     * @param message the message to colorize
     * @return the colorized message as a TextComponent
     */
    public static TextComponent colorize(String message) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(message);
    }

    /**
     * Colors a message using the '&' character for color codes and returns as a String.
     * @param message the message to colorize
     * @return the colorized message as a String
     */
    public static String colorizeString(String message) {
        return LegacyComponentSerializer.legacyAmpersand().serialize(colorize(message));
    }

    /**
     * Sends a message to a CommandSender, ensuring it runs on the main server thread.
     * @param sender the CommandSender to send the message to
     * @param message the message to send
     */
    public static void message(CommandSender sender, String message) {
        RunHelper.runSync(() -> sender.sendMessage(colorize(message)));
    }

    /**
     * Creates a blank component
     * @return The blank component
     */
    public static Component blank() {
        return Component.text("");
    }

}
