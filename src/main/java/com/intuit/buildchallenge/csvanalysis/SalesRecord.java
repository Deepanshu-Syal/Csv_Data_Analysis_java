package com.intuit.buildchallenge.csvanalysis;

public class SalesRecord {
    private final int orderId;
    private final String product;
    private final String category;
    private final double amount;

    public SalesRecord(int orderId, String product, String category, double amount) {
        this.orderId = orderId;
        this.product = product;
        this.category = category;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getProduct() {
        return product;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}
