package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo01_payment.Genimi;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// 主程式 - 模擬執行
public class PaymentSystemSimulation {
    public static void main(String[] args) {
        OrderProcessingService orderService = new OrderProcessingService();

        // 模擬幾筆訂單與付款方式，執行付款流程

        // 訂單 1: 信用卡支付
        Order order1 = new Order(1200.50, "張三");
        CreditCardPayment creditCardPayment = new CreditCardPayment(
                1200.50, // 支付金額
                order1.getOrderId(),
                "4123456789012345",
                "ZHANG SAN",
                "12/25",
                "123"
        );
        orderService.processOrder(order1, creditCardPayment);

        // 訂單 2: 超商代碼支付
        Order order2 = new Order(599.00, "李四");
        ConvenienceStorePayment convenienceStorePayment = new ConvenienceStorePayment(
                599.00, // 支付金額
                order2.getOrderId(),
                "7-ELEVEN"
        );
        orderService.processOrder(order2, convenienceStorePayment);

        // 訂單 3: 行動支付 (模擬金額不足導致失敗)
        Order order3 = new Order(888.00, "王五");
        MobilePayment mobilePaymentInsufficient = new MobilePayment(
                800.00, // 支付金額故意設不足
                order3.getOrderId(),
                "0912345678",
                "Line Pay"
        );
        orderService.processOrder(order3, mobilePaymentInsufficient);

        // 訂單 4: 行動支付 (成功範例)
        Order order4 = new Order(99.00, "趙六");
        MobilePayment mobilePaymentSuccess = new MobilePayment(
                99.00,
                order4.getOrderId(),
                "0987654321",
                "JKO Pay"
        );
        orderService.processOrder(order4, mobilePaymentSuccess);

        // 訂單 5: 信用卡支付 (模擬第三方支付偶爾失敗)
        Order order5 = new Order(250.00, "錢七");
        CreditCardPayment creditCardPaymentFailAttempt = new CreditCardPayment(
                250.00,
                order5.getOrderId(),
                "4123000000000000",
                "QIAN QI",
                "01/24",
                "999"
        );
        orderService.processOrder(order5, creditCardPaymentFailAttempt);
    }
}

// 1. 訂單 (Order) 類別
class Order {
    private String orderId;
    private double amount;
    private String customerName;
    private PaymentMethod paymentMethod; // 新增：訂單關聯付款方式

    public Order(double amount, String customerName) {
        this.orderId = UUID.randomUUID().toString(); // 生成唯一訂單編號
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

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", amount=" + amount +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}

// 2. 抽象類別 PaymentMethod
abstract class PaymentMethod {
    protected double paymentAmount;
    protected String orderId; // 關聯的訂單編號

    public PaymentMethod(double paymentAmount, String orderId) {
        this.paymentAmount = paymentAmount;
        this.orderId = orderId;
    }

    // 定義抽象方法
    public abstract boolean validateAmount(double orderAmount); // 加入訂單金額進行驗證
    public abstract boolean processPayment();
    public abstract String generateReceipt();

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public String getOrderId() {
        return orderId;
    }
}

// 3. 介面 ThirdPartyPaymentGateway
interface ThirdPartyPaymentGateway {
    void connect();
    void disconnect();
    boolean sendTransaction(String transactionId, double amount); // 模擬發送交易
}

// 4. 實作多個子類別繼承 PaymentMethod

// CreditCardPayment
class CreditCardPayment extends PaymentMethod implements ThirdPartyPaymentGateway {
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate; // MM/YY
    private String cvv;
    private boolean connectedToGateway = false;

    public CreditCardPayment(double paymentAmount, String orderId, String cardNumber, String cardHolderName, String expiryDate, String cvv) {
        super(paymentAmount, orderId);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    public boolean validateAmount(double orderAmount) {
        System.out.println("信用卡支付 - 驗證金額: 訂單金額 " + orderAmount + ", 支付金額 " + paymentAmount);
        return this.paymentAmount >= orderAmount; // 支付金額必須大於等於訂單金額
    }

    @Override
    public boolean processPayment() {
        System.out.println("信用卡支付 - 處理付款...");
        connect(); // 連接第三方支付

        // 模擬第三方支付交易
        String transactionId = "CC_TRANS_" + UUID.randomUUID().toString().substring(0, 8);
        boolean success = sendTransaction(transactionId, paymentAmount);

        disconnect(); // 斷開連接

        if (success) {
            System.out.println("信用卡支付成功！交易ID: " + transactionId);
        } else {
            System.out.println("信用卡支付失敗！");
        }
        return success;
    }

    @Override
    public String generateReceipt() {
        return "=== 信用卡支付憑證 ===\n" +
                "訂單編號: " + orderId + "\n" +
                "支付金額: $" + String.format("%.2f", paymentAmount) + "\n" +
                "付款方式: 信用卡 (**** " + cardNumber.substring(cardNumber.length() - 4) + ")\n" +
                "交易時間: " + LocalDateTime.now() + "\n" +
                "=====================";
    }

    @Override
    public void connect() {
        System.out.println("信用卡支付 - 連接第三方支付網關...");
        // 模擬連接邏輯
        this.connectedToGateway = true;
        System.out.println("連接成功！");
    }

    @Override
    public void disconnect() {
        System.out.println("信用卡支付 - 斷開第三方支付網關...");
        // 模擬斷開邏輯
        this.connectedToGateway = false;
        System.out.println("斷開成功！");
    }

    @Override
    public boolean sendTransaction(String transactionId, double amount) {
        if (!connectedToGateway) {
            System.out.println("未連接到支付網關，無法發送交易。");
            return false;
        }
        System.out.println("發送信用卡交易到第三方: TransactionID=" + transactionId + ", Amount=" + amount);
        // 模擬第三方支付回應：隨機成功或失敗
        return Math.random() > 0.1; // 90% 成功率
    }
}

// MobilePayment
class MobilePayment extends PaymentMethod implements ThirdPartyPaymentGateway {
    private String mobilePhoneNumber;
    private String paymentApp; // 例如：Line Pay, JKO Pay, Apple Pay

    private boolean connectedToGateway = false;

    public MobilePayment(double paymentAmount, String orderId, String mobilePhoneNumber, String paymentApp) {
        super(paymentAmount, orderId);
        this.mobilePhoneNumber = mobilePhoneNumber;
        this.paymentApp = paymentApp;
    }

    @Override
    public boolean validateAmount(double orderAmount) {
        System.out.println("行動支付 - 驗證金額: 訂單金額 " + orderAmount + ", 支付金額 " + paymentAmount);
        return this.paymentAmount >= orderAmount; // 支付金額必須大於等於訂單金額
    }

    @Override
    public boolean processPayment() {
        System.out.println("行動支付 - 處理付款...");
        connect(); // 連接第三方支付

        // 模擬第三方支付交易
        String transactionId = "MP_TRANS_" + UUID.randomUUID().toString().substring(0, 8);
        boolean success = sendTransaction(transactionId, paymentAmount);

        disconnect(); // 斷開連接

        if (success) {
            System.out.println("行動支付成功！交易ID: " + transactionId);
        } else {
            System.out.println("行動支付失敗！");
        }
        return success;
    }

    @Override
    public String generateReceipt() {
        return "=== 行動支付憑證 ===\n" +
                "訂單編號: " + orderId + "\n" +
                "支付金額: $" + String.format("%.2f", paymentAmount) + "\n" +
                "付款方式: " + paymentApp + " (手機號碼: " + mobilePhoneNumber + ")\n" +
                "交易時間: " + LocalDateTime.now() + "\n" +
                "====================";
    }

    @Override
    public void connect() {
        System.out.println("行動支付 - 連接第三方支付網關...");
        // 模擬連接邏輯
        this.connectedToGateway = true;
        System.out.println("連接成功！");
    }

    @Override
    public void disconnect() {
        System.out.println("行動支付 - 斷開第三方支付網關...");
        // 模擬斷開邏輯
        this.connectedToGateway = false;
        System.out.println("斷開成功！");
    }

    @Override
    public boolean sendTransaction(String transactionId, double amount) {
        if (!connectedToGateway) {
            System.out.println("未連接到支付網關，無法發送交易。");
            return false;
        }
        System.out.println("發送行動支付交易到第三方: TransactionID=" + transactionId + ", Amount=" + amount);
        // 模擬第三方支付回應：隨機成功或失敗
        return Math.random() > 0.05; // 95% 成功率
    }
}

// ConvenienceStorePayment
class ConvenienceStorePayment extends PaymentMethod {
    private String paymentCode;
    private String convenienceStoreName;

    public ConvenienceStorePayment(double paymentAmount, String orderId, String convenienceStoreName) {
        super(paymentAmount, orderId);
        this.paymentCode = "CS_CODE_" + UUID.randomUUID().toString().substring(0, 6).toUpperCase(); // 生成繳費代碼
        this.convenienceStoreName = convenienceStoreName;
    }

    @Override
    public boolean validateAmount(double orderAmount) {
        System.out.println("超商代碼支付 - 驗證金額: 訂單金額 " + orderAmount + ", 支付金額 " + paymentAmount);
        return this.paymentAmount >= orderAmount; // 支付金額必須大於等於訂單金額
    }

    @Override
    public boolean processPayment() {
        System.out.println("超商代碼支付 - 處理付款...");
        System.out.println("請持繳費代碼 [" + paymentCode + "] 到 " + convenienceStoreName + " 繳費 $" + String.format("%.2f", paymentAmount));
        // 模擬用戶實際前往超商繳費
        // 在實際系統中，這裡會需要一個回調機制或定時查詢來確認支付狀態
        System.out.println("等待超商回報付款狀態...");
        // 這裡我們直接假設成功，在實際應用中會涉及更複雜的非同步處理
        return true;
    }

    @Override
    public String generateReceipt() {
        return "=== 超商代碼支付憑證 ===\n" +
                "訂單編號: " + orderId + "\n" +
                "支付金額: $" + String.format("%.2f", paymentAmount) + "\n" +
                "付款方式: 超商代碼 (" + convenienceStoreName + ")\n" +
                "繳費代碼: " + paymentCode + "\n" +
                "交易時間: " + LocalDateTime.now() + "\n" +
                "=======================";
    }

    public String getPaymentCode() {
        return paymentCode;
    }
}

// 訂單處理服務 (模擬後端核心邏輯)
class OrderProcessingService {
    public void processOrder(Order order, PaymentMethod paymentMethod) {
        System.out.println("\n--- 開始處理訂單 ---");
        System.out.println("訂單資訊: " + order);
        System.out.println("嘗試使用 " + paymentMethod.getClass().getSimpleName() + " 進行支付...");

        // 1. 確認付款金額
        if (!paymentMethod.validateAmount(order.getAmount())) {
            System.out.println("支付失敗: 支付金額與訂單金額不符或不足。");
            return;
        }

        // 2. 執行付款
        boolean paymentSuccess = paymentMethod.processPayment();

        if (paymentSuccess) {
            // 3. 產生付款憑證
            String receipt = paymentMethod.generateReceipt();
            System.out.println(receipt);
            System.out.println("訂單 " + order.getOrderId() + " 支付成功！");
            order.setPaymentMethod(paymentMethod); // 將付款方式設定到訂單
        } else {
            System.out.println("訂單 " + order.getOrderId() + " 支付失敗。");
        }
        System.out.println("--- 訂單處理結束 ---\n");
    }
}



