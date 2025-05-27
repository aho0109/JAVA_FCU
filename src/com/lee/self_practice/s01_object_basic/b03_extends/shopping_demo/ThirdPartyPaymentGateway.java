package com.lee.self_practice.s01_object_basic.b03_extends.shopping_demo;


// 必須是一個介面
//定義：
//connect()
//disconnect()
//sendTransaction()

public interface ThirdPartyPaymentGateway {
    // 與第三方支付廠商建立連線。
    // 信用卡或行動支付在交易前，先跟第三方支付 API 建立 Session 或登入。
    void connect();

    // 結束與第三方支付廠商的連線。
    // 完成付款後，關閉與 API 的 session
    // 清除登入資訊
    void disconnect();

    // 把交易資料送給第三方支付廠商。
    // 金額、訂單編號、客戶資訊、付款方式資料送給第三方
    // 第三方回傳交易結果（成功/失敗、交易序號）
    void sendTransaction();
}
