package com.lee.self_practice.s01_object_basic.b03_extends.shopping_demo;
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

// 設計抽象類別 PaymentMethod
//定義介面 ThirdPartyPaymentGateway
//實作多個子類別繼承 PaymentMethod
//
//某些付款方式同時實作 ThirdPartyPaymentGateway 介面
// CreditCardPayment 和 MobilePayment 必須同時繼承 PaymentMethod 並實作 ThirdPartyPaymentGateway
// ConvenienceStorePayment 只繼承 PaymentMethod，不對接第三方
// 模擬幾筆訂單與付款方式，執行付款流程
public class Main {

}
