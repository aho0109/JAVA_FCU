package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05272;

public class Main {
  public static void main(String[] args) {
    Payment linePay = new LinePay();
    Order order = new Order(linePay, 100);
    order.processOrder();

    ApplePay applePay = new ApplePay();
    Order monitorOrder = new Order(applePay,
        6000);
    monitorOrder.processOrder();

    //Payment.label = "測試修改";

    System.out.println(Payment.label);
  }
}
