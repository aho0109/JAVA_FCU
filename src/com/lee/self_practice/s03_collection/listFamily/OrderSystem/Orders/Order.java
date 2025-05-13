package com.lee.self_practice.s03_collection.listFamily.OrderSystem.Orders;

public class Order {
    int orderId;
    String customerName;
    boolean isVIP;
    int priority; // VIP專用，數字越小越優先，
    String details;

    // VIP用
    public Order(int orderId, String customerName, boolean isVIP, int priority, String details) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.isVIP = isVIP;
        this.priority = priority;
        this.details = details;
    }

    // 非VIP用
    public Order(int orderId, String customerName, String details) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.isVIP = false;
        this.priority = 99;
        this.details = details;
    }

    public Order(String customerName, String details) {
        this.customerName = customerName;
        this.isVIP = false;
        this.priority = 99;
        this.details = details;
    }

    public String toString() {
        return "【" +
                orderId +
                ", " + customerName +
                ", " + isVIP +
                ", " + priority +
                ", " + details +
                "】";
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public boolean isVIP() {
        return isVIP;
    }

    public int getPriority() {
        return priority;
    }

    public String getDetails() {
        return details;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setVIP(boolean VIP) {
        isVIP = VIP;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
