package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05272;

public class LinePay implements Payment{
  @Override
  public void pay(int amount) {
    System.out.println("使用Linepay支付了"+amount);
  }
}
