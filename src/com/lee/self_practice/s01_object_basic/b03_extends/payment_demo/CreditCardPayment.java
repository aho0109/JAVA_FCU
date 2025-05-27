package com.lee.self_practice.s01_object_basic.b03_extends.payment_demo;

// 同時繼承 PaymentMethod 並實作 ThirdPartyPaymentGateway
public class CreditCardPayment extends PaymentMethod implements ThirdPartyPaymentGateway {
    // 檢查訂單金額是否合法。
    // 金額必須大於 0，才可以付款。
    // 有些付款方式可能有金額上限，例如超商代碼上限 2 萬，信用卡無上限。
    public boolean validateAmount(Order order) {
        // 檢查大於0
        return super.validateAmount(order);
    }

    // 執行實際付款行為。
    // 如果是信用卡付款 → 呼叫信用卡第三方 API
    // 如果是超商代碼 → 產生超商付款代碼，顯示給客戶
    public boolean processPayment(Order order) {
        boolean doPay = validateAmount(order);
        boolean isPaySucceed = false;
        if (doPay) {
            connect();
            System.out.println("信用卡刷卡金額：" + order.getAmount());
            isPaySucceed = true;
            disconnect();
        }
        return isPaySucceed;
    }

    // 付款完成後，產生一張付款憑證，證明客戶已經付款。
    // 可能包含：訂單編號、金額、付款方式、交易時間、交易序號（若有）
    // 可以是純文字、PDF、或傳給第三方系統留存
    void generateReceipt(Order order) {
        System.out.println("刷卡成功，消費明細如下：\n" + order.toString());
    }

    // 第三方
    // 與第三方支付廠商建立連線。
    // 信用卡或行動支付在交易前，先跟第三方支付 API 建立 Session 或登入。
    public void connect() {
        System.out.println("連線成功");
    }

    // 結束與第三方支付廠商的連線。
    // 完成付款後，關閉與 API 的 session
    // 清除登入資訊
    public void disconnect() {
        System.out.println("關閉連線");
    }

    // 把交易資料送給第三方支付廠商。
    // 金額、訂單編號、客戶資訊、付款方式資料送給第三方
    // 第三方回傳交易結果（成功/失敗、交易序號）
    public void sendTransaction() {

    }
}
