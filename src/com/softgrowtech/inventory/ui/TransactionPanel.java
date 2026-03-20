package com.softgrowtech.inventory.ui;

import com.softgrowtech.inventory.model.Product;
import com.softgrowtech.inventory.model.Transaction;
import com.softgrowtech.inventory.service.InventoryService;
import com.softgrowtech.inventory.util.Styles;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class TransactionPanel extends JPanel {
    private InventoryService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    public TransactionPanel(InventoryService service) {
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

        JLabel title = new JLabel("Stock History");
        title.setFont(Styles.TITLE_FONT);
        title.setForeground(Styles.TEXT_DARK);

        titleContainer.add(title, BorderLayout.NORTH);
        header.add(titleContainer, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        
        JButton transBtn = createStyledButton("Record Stock Movement", Styles.COLOR_GREEN);
        transBtn.addActionListener(e -> showTransactionDialog());
        
        actions.add(transBtn);
        header.add(actions, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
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
        
        btn.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(bg, 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        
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

    private void setupTable() {
        String[] columns = {"ID", "Product", "Type", "Qty", "Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setSelectionBackground(new Color(230, 240, 255));
        
        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setForeground(Styles.TEXT_SECONDARY);
        table.getTableHeader().setFont(Styles.SMALL_FONT);
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Styles.CARD_BORDER));

        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(Styles.CARD_BORDER, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Transaction> transactions = service.getAllTransactions();
        for (Transaction t : transactions) {
            tableModel.addRow(new Object[]{
                t.getTransactionId(), 
                t.getProductName(), 
                t.getType(), 
                t.getQuantity(), 
                dateFormat.format(t.getDate())
            });
        }
    }

    private void showTransactionDialog() {
        List<Product> products = service.getAllProducts();
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No products available!");
            return;
        }

        JComboBox<Product> productBox = new JComboBox<>(products.toArray(new Product[0]));
        JTextField qtyField = new JTextField();
        JComboBox<Transaction.Type> typeBox = new JComboBox<>(Transaction.Type.values());

        Object[] message = {
            "Select Product:", productBox,
            "Quantity:", qtyField,
            "Type:", typeBox
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Record Transaction", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Product p = (Product) productBox.getSelectedItem();
                int qty = Integer.parseInt(qtyField.getText());
                Transaction.Type type = (Transaction.Type) typeBox.getSelectedItem();
                
                service.recordTransaction(p.getId(), qty, type);
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }
}
