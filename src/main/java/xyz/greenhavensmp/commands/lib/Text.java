package xyz.greenhavensmp.commands.lib;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;

public class Text {

    public static String format(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public static TextComponent formatToComponent(String message) {
        return LegacyComponentSerializer.legacy('&').deserialize(message);
    }

    @Deprecated
    public static String capitalize(String s) {

        // create a string
        String[] words = s.split("\\s");
        StringBuilder capitalizeStr = new StringBuilder();

        for (String word : words) {
            // Capitalize first letter
            String firstLetter = word.substring(0, 1);

            // Get remaining letter
            String remainingLetters = word.substring(1);
            capitalizeStr.append(firstLetter.toUpperCase()).append(remainingLetters).append(" ");
        }

        return capitalizeStr.toString();
    }

}
