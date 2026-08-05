package com.voidnur.client.gui;

import java.awt.Color;

public class UIUtils {
    public static Color DARK_BG = new Color(10, 10, 10, 220);
    public static Color GOLD = new Color(0xE0C080);
    public static Color BRONZE = new Color(0x8B3A1A);
    public static Color BLOOD = new Color(0xA52A2A);
    public static Color SILVER = new Color(0xC0C0C0);
    public static Color DARK_GOLD = new Color(0xB8860B);

    public static int rgbToHex(Color color) {
        return color.getRGB();
    }

    public static Color hexToRgb(int hex) {
        return new Color(hex);
    }
}
