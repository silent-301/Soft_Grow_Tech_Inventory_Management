package com.softgrowtech.inventory.ui;

import com.softgrowtech.inventory.model.Product;
import com.softgrowtech.inventory.service.InventoryService;
import com.softgrowtech.inventory.util.Styles;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductPanel extends JPanel {
    private InventoryService service;
    private JTable table;
    private DefaultTableModel tableModel;

    public ProductPanel(InventoryService service) {
        this.service = service;
        setLayout(new BorderLayout());
        setBackground(Styles.BACKGROUND_LIGHT);
        setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));

        setupHeader();
        setupTable();
    }

    private void setupHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Styles.BACKGROUND_LIGHT);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel titleContainer = new JPanel(new BorderLayout());
        titleContainer.setOpaque(false);
        
        JLabel title = new JLabel("All Items");
        title.setFont(Styles.TITLE_FONT);
        title.setForeground(Styles.TEXT_DARK);
        
        titleContainer.add(title, BorderLayout.NORTH);
        header.add(titleContainer, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        
        JButton printBtn = createStyledButton("Export Report", new Color(108, 117, 125));
        printBtn.addActionListener(e -> printReport());
        
        JButton addBtn = createStyledButton("+ New", Styles.ACCENT_RED);
        addBtn.addActionListener(e -> showAddDialog());
        
        actions.add(printBtn);
        actions.add(addBtn);
        header.add(actions, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void setupTable() {
        String[] columns = {"ID", "Name", "Category", "Quantity", "Price"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(230, 240, 255));
        table.setSelectionForeground(Styles.TEXT_DARK);
        
        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setForeground(Styles.TEXT_SECONDARY);
        table.getTableHeader().setFont(Styles.SMALL_FONT);
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Styles.CARD_BORDER));

        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(Styles.CARD_BORDER, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // CRUD Actions Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JButton editBtn = createStyledButton("Edit", Styles.ACCENT_RED);
        editBtn.addActionListener(e -> showEditDialog());
        
        JButton deleteBtn = createStyledButton("Delete", new Color(150, 150, 150));
        deleteBtn.addActionListener(e -> deleteProduct());

        footer.add(editBtn);
        footer.add(deleteBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Product> products = service.getAllProducts();
        for (Product p : products) {
            tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getCategory(), p.getQuantity(), String.format("$%.2f", p.getPrice())});
        }
    }

    private void showEditDialog() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to edit.");
            return;
        }

        String id = (String) table.getValueAt(row, 0);
        Product existing = service.getAllProducts().stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);

        if (existing == null) return;

        JTextField nameField = new JTextField(existing.getName());
        JTextField catField = new JTextField(existing.getCategory());
        JTextField qtyField = new JTextField(String.valueOf(existing.getQuantity()));
        JTextField priceField = new JTextField(String.valueOf(existing.getPrice()));

        Object[] message = {
            "Name:", nameField,
            "Category:", catField,
            "Quantity:", qtyField,
            "Price:", priceField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Edit Product: " + id, JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                existing.setName(nameField.getText());
                existing.setCategory(catField.getText());
                existing.setQuantity(Integer.parseInt(qtyField.getText()));
                existing.setPrice(Double.parseDouble(priceField.getText()));
                service.updateProduct(existing);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error updating product.");
            }
        }
    }

    private void deleteProduct() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String id = (String) table.getValueAt(row, 0);
            service.deleteProduct(id);
            refreshTable();
        }
    }

    private void printReport() {
        try {
            boolean complete = table.print(JTable.PrintMode.FIT_WIDTH, 
                new java.text.MessageFormat("Inventory Report - Soft Grow Tech"), 
                new java.text.MessageFormat("Page {0}"));
            if (complete) {
                JOptionPane.showMessageDialog(this, "Printing/Exporting Complete!");
            }
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage());
        }
    }
    private void showAddDialog() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField catField = new JTextField();
        JTextField qtyField = new JTextField();
        JTextField priceField = new JTextField();

        Object[] message = {
            "ID:", idField,
            "Name:", nameField,
            "Category:", catField,
            "Quantity:", qtyField,
            "Price:", priceField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add New Product", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Product p = new Product(
                    idField.getText(),
                    nameField.getText(),
                    catField.getText(),
                    Integer.parseInt(qtyField.getText()),
                    Double.parseDouble(priceField.getText())
                );
                service.addProduct(p);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please check numbers.");
            }
        }
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(true);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setFont(Styles.SUBTITLE_FONT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Elegant flat border
        btn.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(bg, 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        
        // Smooth Hover Effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(bg.darker());
                btn.setBorder(new LineBorder(bg.darker(), 1));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(bg);
                btn.setBorder(new LineBorder(bg, 1));
            }
        });
        
        return btn;
    }
}
