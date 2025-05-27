package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo01_payment.Grok;

import java.util.UUID;

// 訂單類
class OrderGrok {
    private String orderId;
    private double amount;
    private String customerName;

    public OrderGrok(String customerName, double amount) {
        this.orderId = UUID.randomUUID().toString();
        this.amount = amount;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCustomerName() {
        return customerName;
    }
}

// 第三方支付網關介面
interface ThirdPartyPaymentGateway {
    boolean connect();
    boolean disconnect();
    boolean sendTransaction(double amount);
}

// 抽象付款方式類
abstract class PaymentMethod {
    protected double amount;
    protected String orderId;

    public PaymentMethod(double amount, String orderId) {
        this.amount = amount;
        this.orderId = orderId;
    }

    abstract boolean validateAmount();
    abstract boolean processPayment();
    abstract String generateReceipt();
}

// 信用卡付款
class CreditCardPayment extends PaymentMethod implements ThirdPartyPaymentGateway {
    private String cardNumber;

    public CreditCardPayment(double amount, String orderId, String cardNumber) {
        super(amount, orderId);
        this.cardNumber = cardNumber;
    }

    @Override
    boolean validateAmount() {
        System.out.println("Validating credit card amount: " + amount);
        return amount > 0;
    }

    @Override
    boolean processPayment() {
        if (!connect()) {
            return false;
        }
        boolean success = sendTransaction(amount);
        disconnect();
        System.out.println("Credit card payment processed: " + (success ? "Success" : "Failed"));
        return success;
    }

    @Override
    String generateReceipt() {
        return "Credit Card Receipt: Order " + orderId + ", Amount: " + amount + ", Card: ****" + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public boolean connect() {
        System.out.println("Connecting to credit card payment gateway...");
        return true;
    }

    @Override
    public boolean disconnect() {
        System.out.println("Disconnecting from credit card payment gateway...");
        return true;
    }

    @Override
    public boolean sendTransaction(double amount) {
        System.out.println("Sending credit card transaction: " + amount);
        return true;
    }
}

// 行動支付
class MobilePayment extends PaymentMethod implements ThirdPartyPaymentGateway {
    private String mobileApp;

    public MobilePayment(double amount, String orderId, String mobileApp) {
        super(amount, orderId);
        this.mobileApp = mobileApp;
    }

    @Override
    boolean validateAmount() {
        System.out.println("Validating mobile payment amount: " + amount);
        return amount > 0;
    }

    @Override
    boolean processPayment() {
        if (!connect()) {
            return false;
        }
        boolean success = sendTransaction(amount);
        disconnect();
        System.out.println("Mobile payment processed: " + (success ? "Success" : "Failed"));
        return success;
    }

    @Override
    String generateReceipt() {
        return "Mobile Payment Receipt: Order " + orderId + ", Amount: " + amount + ", App: " + mobileApp;
    }

    @Override
    public boolean connect() {
        System.out.println("Connecting to mobile payment gateway...");
        return true;
    }

    @Override
    public boolean disconnect() {
        System.out.println("Disconnecting from mobile payment gateway...");
        return true;
    }

    @Override
    public boolean sendTransaction(double amount) {
        System.out.println("Sending mobile payment transaction: " + amount);
        return true;
    }
}

// 超商代碼付款
class ConvenienceStorePayment extends PaymentMethod {
    private String storeCode;

    public ConvenienceStorePayment(double amount, String orderId, String storeCode) {
        super(amount, orderId);
        this.storeCode = storeCode;
    }

    @Override
    boolean validateAmount() {
        System.out.println("Validating convenience store payment amount: " + amount);
        return amount > 0 && amount <= 30000; // 超商付款通常有金額上限
    }

    @Override
    boolean processPayment() {
        System.out.println("Generating convenience store payment code: " + storeCode);
        System.out.println("Convenience store payment processed: Success");
        return true;
    }

    @Override
    String generateReceipt() {
        return "Convenience Store Receipt: Order " + orderId + ", Amount: " + amount + ", Store Code: " + storeCode;
    }
}

// 主程式：模擬訂單與付款流程
public class OrderPaymentSystem {
    public static void main(String[] args) {
        // 創建訂單
        OrderGrok order1 = new OrderGrok("Alice", 1000.0);
        OrderGrok order2 = new OrderGrok("Bob", 500.0);
        OrderGrok order3 = new OrderGrok("Charlie", 2000.0);

        // 創建不同付款方式
        PaymentMethod creditCard = new CreditCardPayment(order1.getAmount(), order1.getOrderId(), "1234567890123456");
        PaymentMethod mobile = new MobilePayment(order2.getAmount(), order2.getOrderId(), "LinePay");
        PaymentMethod convenience = new ConvenienceStorePayment(order3.getAmount(), order3.getOrderId(), "CS123456");

        // 處理訂單1：信用卡付款
        System.out.println("\nProcessing Order 1 (Credit Card):");
        if (creditCard.validateAmount() && creditCard.processPayment()) {
            System.out.println(creditCard.generateReceipt());
        }

        // 處理訂單2：行動支付
        System.out.println("\nProcessing Order 2 (Mobile Payment):");
        if (mobile.validateAmount() && mobile.processPayment()) {
            System.out.println(mobile.generateReceipt());
        }

        // 處理訂單3：超商代碼付款
        System.out.println("\nProcessing Order 3 (Convenience Store):");
        if (convenience.validateAmount() && convenience.processPayment()) {
            System.out.println(convenience.generateReceipt());
        }
    }
}