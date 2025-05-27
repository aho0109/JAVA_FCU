package com.lee.self_practice.s01_object_basic.b03_extends.payment_demo;
// 「訂單與付款處理系統」。
//📌 系統需求：
//訂單（Order）：每張訂單有訂單編號、金額、客戶名稱。
//系統支援多種付款方式（PaymentMethod），例如：
//信用卡（CreditCardPayment）
//超商代碼（ConvenienceStorePayment）
//行動支付（MobilePayment）

//每種付款方式都有不同的付款流程，但都需要：
//確認付款金額
//執行付款
//產生付款憑證
//公司有些付款方式會跟第三方支付廠商對接，例如行動支付，信用卡。

import java.util.Scanner;

// 設計抽象類別 PaymentMethod
//定義介面 ThirdPartyPaymentGateway
//實作多個子類別繼承 PaymentMethod
//
//某些付款方式同時實作 ThirdPartyPaymentGateway 介面
// CreditCardPayment 和 MobilePayment 必須同時繼承 PaymentMethod 並實作 ThirdPartyPaymentGateway
// ConvenienceStorePayment 只繼承 PaymentMethod，不對接第三方
// 模擬幾筆訂單與付款方式，執行付款流程
public class Main {
    public static void main(String[] args) {
        Order order00 = new Order(1, 9999, "林爸爸");
        Order order01 = new Order(1, 999999, "蕭某人");
        Scanner scanner = new Scanner(System.in);
        System.out.println("請選擇付款方式： 1.信用卡 2.手機轉帳 3.超商代碼繳費");
        // 選擇付款方式
        //PaymentMethod paymentMethod = selectPaymentMethod(scanner.nextInt());
        pay(scanner.nextInt(), order00);
        pay(scanner.nextInt(), order01);

    }

    static void pay(int i, Order order) {
        PaymentMethod paymentMethod = selectPaymentMethod(i);
        if (paymentMethod.processPayment(order)) {
            paymentMethod.generateReceipt(order);
        } else {
            System.out.println("交易失敗");
        }
    }

    static PaymentMethod selectPaymentMethod(int i) {
        switch(i){
            case 1 :
                return new CreditCardPayment();
            case 2 :
                return new MobilePayment();
            case 3 :
                return new ConvenienceStorePayment();
            default :
                return new PaymentMethod() {
                    @Override
                    public boolean processPayment(Order order) {
                        return false;
                    }

                    @Override
                    void generateReceipt(Order order) {
                        System.out.println("請確實選擇付款方式");
                    }
                };
        }
    }




}
