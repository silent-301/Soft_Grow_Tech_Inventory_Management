package com.softgrowtech.inventory.service;

import com.softgrowtech.inventory.model.Product;
import com.softgrowtech.inventory.model.Transaction;
import com.softgrowtech.inventory.util.Database;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class InventoryService {
    private List<Product> products;
    private List<Transaction> transactions;

    public InventoryService() {
        this.products = Database.loadProducts();
        this.transactions = Database.loadTransactions();
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
        Database.saveProducts(products);
    }

    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                products.set(i, product);
                break;
            }
        }
        Database.saveProducts(products);
    }

    public void deleteProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
        Database.saveProducts(products);
    }

    public void recordTransaction(String productId, int quantity, Transaction.Type type) {
        Product product = products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElse(null);

        if (product != null) {
            String transactionId = UUID.randomUUID().toString().substring(0, 8);
            Transaction t = new Transaction(transactionId, productId, product.getName(), quantity, type);
            transactions.add(t);
            
            if (type == Transaction.Type.IN) {
                product.setQuantity(product.getQuantity() + quantity);
            } else {
                product.setQuantity(product.getQuantity() - quantity);
            }
            
            Database.saveProducts(products);
            Database.saveTransactions(transactions);
        }
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public double getTotalInventoryValue() {
        return products.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
    }

    public int getTotalProductsCount() {
        return products.size();
    }
}
