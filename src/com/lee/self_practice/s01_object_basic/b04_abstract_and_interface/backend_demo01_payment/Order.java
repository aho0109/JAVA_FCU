package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo01_payment;

public class Order {
    private int orderId;
    private double amount;
    private String userName;

    public Order() {}

    public Order(int orderId, double amount, String userName) {
        this.orderId = orderId;
        this.amount = amount;
        this.userName = userName;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public String getUserName() {
        return userName;
    }

    public String toString() {
        return "【訂單編號】" + orderId + "【消費金額】" + amount + "【消費人】" + userName;
    }
}
