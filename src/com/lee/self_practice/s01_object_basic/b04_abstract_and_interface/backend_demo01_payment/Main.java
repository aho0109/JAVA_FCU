package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo01_payment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Order order00 = new Order(1, 9999, "林爸爸");
        Order order01 = new Order(1, 999999, "蕭某人");
        Scanner scanner = new Scanner(System.in);
        System.out.println("請選擇付款方式： 1.信用卡 2.手機轉帳 3.超商代碼繳費");
        // 選擇付款方式
        pay(scanner.nextInt(), order00);
        pay(scanner.nextInt(), order01);

    }

    // 主要方法，
    static void pay(int i, Order order) {
        PaymentMethod paymentMethod = selectPaymentMethod(i);
        if (paymentMethod.processPayment(order)) {
            paymentMethod.generateReceipt(order);
        } else {
            System.out.println("交易失敗");
        }
    }

    // 根據使用者選擇，決定接order的型別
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
