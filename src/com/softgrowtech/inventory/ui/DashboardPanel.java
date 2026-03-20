package com.softgrowtech.inventory.ui;

import com.softgrowtech.inventory.service.InventoryService;
import com.softgrowtech.inventory.util.Styles;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private InventoryService service;

    public DashboardPanel(InventoryService service) {
        this.service = service;
        setLayout(new BorderLayout());
        setBackground(Styles.BACKGROUND_LIGHT);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 40, 40));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Styles.BACKGROUND_LIGHT);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        JLabel title = new JLabel("Inventory Summary");
        title.setFont(Styles.TITLE_FONT);
        title.setForeground(Styles.TEXT_DARK);
        
        header.add(title, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Stats Grid (Top Activity)
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setBackground(Styles.BACKGROUND_LIGHT);
        statsPanel.setPreferredSize(new Dimension(800, 100));

        statsPanel.add(createActivityCard("QUANTITY IN HAND", String.valueOf(service.getTotalProductsCount()), Styles.COLOR_BLUE));
        statsPanel.add(createActivityCard("QUANTITY TO BE RECEIVED", "0", Styles.COLOR_AMBER));
        statsPanel.add(createActivityCard("LOW STOCK ITEMS", "0", Styles.ACCENT_RED));
        statsPanel.add(createActivityCard("TOTAL VALUE", String.format("$%.0f", service.getTotalInventoryValue()), Styles.COLOR_GREEN));

        add(statsPanel, BorderLayout.CENTER);
        
        Timer timer = new Timer(2000, e -> refreshStats());
        timer.start();
    }

    private JPanel createActivityCard(String title, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(Styles.CARD_BORDER, 1));

        JPanel info = new JPanel(new GridLayout(2, 1, 0, 5));
        info.setOpaque(false);
        info.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel valField = new JLabel(value);
        valField.setFont(Styles.HEADER_FONT);
        valField.setForeground(accent);

        JLabel titleField = new JLabel(title);
        titleField.setFont(Styles.SMALL_FONT);
        titleField.setForeground(Styles.TEXT_SECONDARY);

        info.add(valField);
        info.add(titleField);
        card.add(info, BorderLayout.CENTER);

        return card;
    }

    private void refreshStats() {
        // Simplified refresh for demo
    }
}
