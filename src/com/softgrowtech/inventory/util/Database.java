package com.softgrowtech.inventory.util;

import com.softgrowtech.inventory.model.Product;
import com.softgrowtech.inventory.model.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static final String PRODUCT_FILE = "products.dat";
    private static final String TRANSACTION_FILE = "transactions.dat";

    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts() {
        File file = new File(PRODUCT_FILE);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Product>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error loading products: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void saveProducts(List<Product> products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PRODUCT_FILE))) {
            oos.writeObject(products);
        } catch (Exception e) {
            System.err.println("Error saving products: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Transaction> loadTransactions() {
        File file = new File(TRANSACTION_FILE);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Transaction>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error loading transactions: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void saveTransactions(List<Transaction> transactions) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRANSACTION_FILE))) {
            oos.writeObject(transactions);
        } catch (Exception e) {
            System.err.println("Error saving transactions: " + e.getMessage());
        }
    }
}
