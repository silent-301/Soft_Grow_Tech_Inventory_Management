package com.softgrowtech.inventory.model;

import java.io.Serializable;
import java.util.Date;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type { IN, OUT }

    private String transactionId;
    private String productId;
    private String productName;
    private int quantity;
    private Type type;
    private Date date;

    public Transaction(String transactionId, String productId, String productName, int quantity, Type type) {
        this.transactionId = transactionId;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.type = type;
        this.date = new Date();
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public Type getType() { return type; }
    public Date getDate() { return date; }
}
