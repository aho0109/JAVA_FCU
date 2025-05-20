package com.lee.self_practice.s04_cm.Practice0520_2;

public class Model {
}

class Product {
    private final int productId;
    private final String productName;
    private final String category;

    protected Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }

    protected int getProductId() { return productId; }
    protected String getProductName() { return productName; }
    protected String getCategory() { return category; }

    @Override
    public String toString() {
        return "Product【" + "productId=" + productId + ", productName='" + productName + '\'' + ", category='" + category + '\'' + '】';
    }
}

class Customer {
    private final int customerId;
    private final String customerName;

    protected Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    protected int getCustomerId() { return customerId; }
    protected String getCustomerName() { return customerName; }

    @Override
    public String toString() {
        return "Customer【" + "customerId=" + customerId + ", customerName='" + customerName + '\'' + '】';
    }
}
// 一筆訂單可以有多條 OrderItem。
// 一個 Order 物件通常包含一個或多個 OrderItem 物件。
// Order 的 amount 就是其所有關聯 OrderItem 的 (quantity * pricePerItem) 總和（可能再加減其他費用）。
class Order {
    private final int orderId;
    private final int customerId;
    private final double amount;

    protected Order(int orderId, int customerId, double amount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
    }

    protected int getOrderId() { return orderId; }
    protected int getCustomerId() { return customerId; }
    protected double getAmount() { return amount; }

    @Override
    public String toString() {
        return "Order【" + "orderId=" + orderId + ", customerId=" + customerId + ", amount=" + amount + '】';
    }
}

class OrderItem {
    private final int orderItemId;
    private final int orderId;
    private final int productId;
    private int quantity;
    private double pricePerItem;

    protected OrderItem(int orderItemId, int orderId, int productId, int quantity, double pricePerItem) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    protected int getOrderItemId() { return orderItemId; }
    protected int getOrderId() { return orderId; }
    protected int getProductId() { return productId; }
    protected int getQuantity() { return quantity; }
    protected double getPricePerItem() { return pricePerItem; }

    @Override
    public String toString() {
        return "OrderItem【" + "orderItemId=" + orderItemId + ", orderId=" + orderId + ", productId=" + productId + ", quantity=" + quantity + ", pricePerItem=" + pricePerItem + '】';
    }
}
