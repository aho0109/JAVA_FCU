package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q02;

import java.util.Scanner;

public class CarGame {
    public static void main(String[] args) {
        // 使用者輸入兩輛賽車的名稱。
        // 程式自動生成這兩台賽車的車款、馬力與加速劑數量。
        Scanner sc = new Scanner(System.in);
        System.out.println("請輸入第一輛賽車的名稱:");
        Car car01 = new Car(sc.nextLine());
        System.out.println("請輸入第二輛賽車的名稱:");
        Car car02 = new Car(sc.nextLine());

        // 使用 Track 進行比賽，並根據規則決定勝負。
        // 印出比賽結束後的勝者名稱、車款與最終馬力。
        Track.race(car01, car02);
    }
}
