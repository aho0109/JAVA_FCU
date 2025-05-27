package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo01_payment;

public class ConvenienceStorePayment extends PaymentMethod{
    // 檢查訂單金額是否合法。
    // 金額必須大於 0，才可以付款。
    // 有些付款方式可能有金額上限，例如超商代碼上限 2 萬，信用卡無上限。
    public boolean validateAmount(Order order) {
        boolean isContinue = super.validateAmount(order);
        // 檢查大於0
        if (order.getAmount() > 20000) {
            System.out.println("超商代碼上限 2 萬");
            isContinue = false;
        }
        return isContinue;
    }

    // 執行實際付款行為。
    // 如果是信用卡付款 → 呼叫信用卡第三方 API
    // 如果是超商代碼 → 產生超商付款代碼，顯示給客戶
    public boolean processPayment(Order order) {
        boolean doPay = validateAmount(order);
        boolean isPaySucceed = false;
        if (doPay) {
            int payCode = (int) ((Math.random()+1)*10000);
            System.out.println("您的繳費代碼：" + payCode);
            isPaySucceed = true;
        } else {
            System.out.println("請選擇其他付款方式");
        }
        return isPaySucceed;
    }

    // 付款完成後，產生一張付款憑證，證明客戶已經付款。
    // 可能包含：訂單編號、金額、付款方式、交易時間、交易序號（若有）
    // 可以是純文字、PDF、或傳給第三方系統留存
    void generateReceipt(Order order) {
        System.out.println("代碼繳費完成，消費明細如下：\n" + order.toString());
    }
}
