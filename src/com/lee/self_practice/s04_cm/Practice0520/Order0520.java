package com.lee.self_practice.s04_cm.Practice0520;

public class Order0520 {
    private int orderId;
    private int customerId;
    private double amount;

    public Order0520() {}

    public Order0520(int orderId, int customerId, double amount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }

    // 建議也覆寫 toString() 方法，方便印出 Order 物件時觀察
    @Override
    public String toString() {
        return "Order0520【" +
                "orderId=" + orderId +
                ", customerId=" + customerId +
                ", amount=" + amount +
                '】';
    }
}
