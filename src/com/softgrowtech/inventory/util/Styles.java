package com.softgrowtech.inventory.util;

import java.awt.*;
import javax.swing.UIManager;

public class Styles {
    // Zoho-Inspired Color Palette
    public static final Color ACCENT_RED = new Color(229, 57, 53); // Zoho Vibrant Red
    public static final Color SIDEBAR_DARK = new Color(26, 26, 37); // Zoho Sidebar
    public static final Color BACKGROUND_LIGHT = new Color(245, 247, 250); // Zoho Workspace
    public static final Color CARD_BORDER = new Color(224, 224, 224);
    public static final Color TEXT_DARK = new Color(33, 33, 33);
    public static final Color TEXT_SECONDARY = new Color(117, 117, 117);
    
    // Workflow Colors
    public static final Color COLOR_BLUE = new Color(25, 118, 210);
    public static final Color COLOR_GREEN = new Color(56, 142, 60);
    public static final Color COLOR_AMBER = new Color(245, 124, 0);

    // Modern Typography
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font CARD_VALUE_FONT = new Font("Segoe UI", Font.BOLD, 32);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);

    public static void applyGlobalStyles() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("Button.font", NORMAL_FONT);
            UIManager.put("Label.font", NORMAL_FONT);
            UIManager.put("Table.font", NORMAL_FONT);
            UIManager.put("TableHeader.font", SUBTITLE_FONT);
        } catch (Exception ignored) {}
    }
}
