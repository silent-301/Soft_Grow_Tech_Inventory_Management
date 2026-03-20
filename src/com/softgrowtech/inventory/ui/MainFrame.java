package com.softgrowtech.inventory.ui;

import com.softgrowtech.inventory.service.InventoryService;
import com.softgrowtech.inventory.util.Styles;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private InventoryService service;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private List<JButton> sidebarButtons = new ArrayList<>();

    public MainFrame() {
        this.service = new InventoryService();
        setupFrame();
        setupLayout();
    }

    private void setupFrame() {
        setTitle("Soft Grow Tech - Inventory Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Styles.applyGlobalStyles();
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // Main Workspace (Header + Content)
        JPanel workspace = new JPanel(new BorderLayout());
        workspace.setBackground(Styles.BACKGROUND_LIGHT);

        // Top Header
        JPanel header = createTopHeader();
        workspace.add(header, BorderLayout.NORTH);

        // Content Area
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Styles.BACKGROUND_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Add Panels
        contentPanel.add(new DashboardPanel(service), "DASHBOARD");
        contentPanel.add(new ProductPanel(service), "PRODUCTS");
        contentPanel.add(new TransactionPanel(service), "TRANSACTIONS");

        workspace.add(contentPanel, BorderLayout.CENTER);
        add(workspace, BorderLayout.CENTER);
        
        showPanel("DASHBOARD");
    }

    private JPanel createTopHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(800, 60));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Styles.CARD_BORDER));

        // Left: Quick Create
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        left.setOpaque(false);
        JButton quickCreate = new JButton("+");
        quickCreate.setPreferredSize(new Dimension(30, 30));
        quickCreate.setBackground(Styles.ACCENT_RED);
        quickCreate.setForeground(Color.WHITE);
        quickCreate.setFont(new Font("Segoe UI", Font.BOLD, 20));
        quickCreate.setFocusPainted(false);
        quickCreate.setBorder(null);
        quickCreate.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        quickCreate.addActionListener(e -> {
            showPanel("PRODUCTS");
            for (JButton b : sidebarButtons) {
                if (b.getText().equals("Inventory")) {
                    resetSidebarButtons();
                    b.setBackground(Styles.ACCENT_RED);
                    b.setForeground(Color.WHITE);
                }
            }
        });

        left.add(quickCreate);
        header.add(left, BorderLayout.WEST);

        // Center: Search Bar
        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 12));
        center.setOpaque(false);
        JTextField searchField = new JTextField("Search Inventory...");
        searchField.setPreferredSize(new Dimension(400, 35));
        searchField.setFont(Styles.NORMAL_FONT);
        searchField.setForeground(Styles.TEXT_SECONDARY);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Styles.CARD_BORDER, 1, true),
            BorderFactory.createEmptyBorder(0, 15, 0, 15)
        ));
        center.add(searchField);
        header.add(center, BorderLayout.CENTER);

        // Right: Profile/Settings
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        right.setOpaque(false);
        JLabel profile = new JLabel("Admin Profile \u25BE");
        profile.setFont(Styles.SUBTITLE_FONT);
        right.add(profile);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setBackground(Styles.SIDEBAR_DARK);
        sidebar.setLayout(new BorderLayout());

        // Top Branding
        JPanel topBranding = new JPanel(new BorderLayout());
        topBranding.setOpaque(false);
        topBranding.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel title = new JLabel("SOFT GROW");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        
        JLabel subtitle = new JLabel("INVENTORY SYSTEM");
        subtitle.setForeground(Styles.TEXT_SECONDARY);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 10));

        topBranding.add(title, BorderLayout.NORTH);
        topBranding.add(subtitle, BorderLayout.SOUTH);
        sidebar.add(topBranding, BorderLayout.NORTH);

        // Menu Items
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setOpaque(false);
        menuPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        JButton dashBtn = createSidebarButton("Dashboard", "DASHBOARD");
        JButton invBtn = createSidebarButton("Inventory", "PRODUCTS");
        JButton transBtn = createSidebarButton("Transactions", "TRANSACTIONS");

        // Set Dashboard as active by default
        dashBtn.setBackground(Styles.ACCENT_RED);
        dashBtn.setForeground(Color.WHITE);

        menuPanel.add(dashBtn);
        menuPanel.add(invBtn);
        menuPanel.add(transBtn);

        sidebar.add(menuPanel, BorderLayout.CENTER);

        return sidebar;
    }

    private JButton createSidebarButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(220, 50));
        btn.setBackground(Styles.SIDEBAR_DARK);
        btn.setForeground(new Color(180, 180, 180));
        btn.setFont(Styles.NORMAL_FONT);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 10));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (!btn.getBackground().equals(Styles.ACCENT_RED)) {
                    btn.setBackground(new Color(40, 40, 55));
                    btn.setForeground(Color.WHITE);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!btn.getBackground().equals(Styles.ACCENT_RED)) {
                    btn.setBackground(Styles.SIDEBAR_DARK);
                    btn.setForeground(new Color(180, 180, 180));
                }
            }
        });

        btn.addActionListener(e -> {
            resetSidebarButtons();
            btn.setBackground(Styles.ACCENT_RED);
            btn.setForeground(Color.WHITE);
            showPanel(cardName);
        });
        
        sidebarButtons.add(btn);
        return btn;
    }

    private void resetSidebarButtons() {
        for (JButton b : sidebarButtons) {
            b.setBackground(Styles.SIDEBAR_DARK);
            b.setForeground(new Color(180, 180, 180));
        }
    }

    private void showPanel(String name) {
        if (cardLayout != null && contentPanel != null) {
            cardLayout.show(contentPanel, name);
        }
    }
}
