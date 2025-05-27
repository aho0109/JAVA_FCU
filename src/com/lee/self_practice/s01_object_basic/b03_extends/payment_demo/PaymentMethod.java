package com.lee.self_practice.s01_object_basic.b03_extends.payment_demo;

// 一個抽象類別
//包含付款金額、訂單編號
//定義抽象方法：
//validateAmount()
//processPayment()
//generateReceipt()
public abstract class PaymentMethod {
    // 檢查訂單金額是否合法。
    // 金額必須大於 0，才可以付款。
    // 有些付款方式可能有金額上限，例如超商代碼上限 2 萬，信用卡無上限。
    public boolean validateAmount(Order order) {
        boolean isContinue = true;
        if (order.getAmount() < 0) {
            System.out.println("無消費金額");
            return !isContinue;
        }
        return isContinue;
    }

    // 執行實際付款行為。
    // 如果是信用卡付款 → 呼叫信用卡第三方 API
    // 如果是超商代碼 → 產生超商付款代碼，顯示給客戶
    public abstract boolean processPayment(Order order);

    // 付款完成後，產生一張付款憑證，證明客戶已經付款。
    // 可能包含：訂單編號、金額、付款方式、交易時間、交易序號（若有）
    // 可以是純文字、PDF、或傳給第三方系統留存
    void generateReceipt(Order order) {
        System.out.println("消費明細如下：\n" + order.toString());
    }
}
