package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05272;

public class ApplePay implements Payment{
  @Override
  public void pay(int amount) {
    System.out.println("使用ApplePay支付了"+amount);
  }
}
