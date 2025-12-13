package xyz.greenhavensmp.commands.lib;

import net.kyori.adventure.text.format.TextColor;

import java.util.HashMap;
import java.util.Map;

public class ColorCodeHelper {
    private static final Map<Character, TextColor> colorMap = new HashMap<>();

    static {
        colorMap.put('0', TextColor.color(0x000000)); // black
        colorMap.put('1', TextColor.color(0x0000AA)); // dark blue
        colorMap.put('2', TextColor.color(0x00AA00)); // dark green
        colorMap.put('3', TextColor.color(0x00AAAA)); // dark aqua
        colorMap.put('4', TextColor.color(0xAA0000)); // dark red
        colorMap.put('5', TextColor.color(0xAA00AA)); // dark purple
        colorMap.put('6', TextColor.color(0xFFAA00)); // gold
        colorMap.put('7', TextColor.color(0xAAAAAA)); // gray
        colorMap.put('8', TextColor.color(0x555555)); // dark gray
        colorMap.put('9', TextColor.color(0x5555FF)); // blue
        colorMap.put('a', TextColor.color(0x55FF55)); // green
        colorMap.put('b', TextColor.color(0x55FFFF)); // aqua
        colorMap.put('c', TextColor.color(0xFF5555)); // red
        colorMap.put('d', TextColor.color(0xFF55FF)); // light purple
        colorMap.put('e', TextColor.color(0xFFFF55)); // yellow
        colorMap.put('f', TextColor.color(0xFFFFFF)); // white
    }

    /**
     * Get a color from a color code
     * @param code The color code
     * @return Color The color
     */
    public static TextColor getColorFromCode(String code) {
        if (code == null || code.length() < 2 || code.charAt(0) != '&')
            throw new IllegalArgumentException("Invalid color code format: " + code);
        return colorMap.getOrDefault(code.charAt(1), TextColor.color(0xAAAAAA));
    }
}
