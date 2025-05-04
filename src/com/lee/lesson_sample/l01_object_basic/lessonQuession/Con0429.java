package com.lee.lesson_sample.l01_object_basic.lessonQuession;

public class Con0429 {
    public static void main(String[] args) {
        Car car01 = new Car("紅色", "FGH-9856");
        System.out.println(car01.toString());
    }
}
// 顏色 車牌 門四 五位子
class Car {
    String color;
    String carNum;
    int doorNum;
    int seatNum;

    Car(String str, String n) {
        this.color = str;
        this.carNum = n;
        doorNum = 4;
        seatNum = 5;
    }

    public String toString() {
        return "車牌：" + carNum + "\n"
                + "顏色：" + color + "\n"
                + "車門數：" + doorNum + "\n"
                + "座椅數：" + seatNum;
    }
}
