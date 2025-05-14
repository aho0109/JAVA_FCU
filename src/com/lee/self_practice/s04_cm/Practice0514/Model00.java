package com.lee.self_practice.s04_cm.Practice0514;

import java.util.List;

public class Model00 {
}


// 訂單中的商品項目
class OrderItem00 {
    private String productId;
    private String productName;
    private int quantity;
    private double price; // 單價

    // 構造函數
    public OrderItem00(String productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter 方法
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    // 可以根據需要加入 setter, toString 等方法
}

// 訂單
class Order00 {
    private String orderId;
    private String customerId;
    private List<OrderItem00> items;
    private String status; // 例如: "Pending", "Processing", "Completed", "Cancelled"
    private double totalAmount; // 訂單總金額

    // 構造函數
    public Order00(String orderId, String customerId, List<OrderItem00> items, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.status = status;
        // 計算總金額
        this.totalAmount = items.stream()
                .mapToDouble(item -> item.getQuantity() * item.getPrice())
                .sum();
    }

    // Getter 方法
    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public List<OrderItem00> getItems() { return items; }
    public String getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }

    // 可以根據需要加入 setter, toString 等方法
}