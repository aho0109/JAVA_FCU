package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05272;

public class Order {

  private Payment payment;
  private int amount;


  public Order(Payment payment) {
    this.payment = payment;
  }

  public Order(Payment payment, int amount) {
    this.payment = payment;
    this.amount = amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public void processOrder() {
    payment.pay(amount);
  }


}
