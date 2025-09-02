package com.lee.self_practice.s100;

import com.sun.jdi.Value;

import java.util.Scanner;

public class PlayGround0902 {

    public static void main(String[] args) {
        PlayGround0902 playGround0902 = new PlayGround0902();

        playGround0902.testOne();
        playGround0902.testTwo();
        playGround0902.testThree();
        // playGround0902.testFive();
        playGround0902.testSix();
    }

    void testOne() {
        System.out.println("【testOne】");
        char a = 'Z'; // Z 在 ASCII 中代表 90
        char b = 'Z';

        a++; // 90++

        System.out.println(a);
        System.out.println(b + 1);
        System.out.println(a + 1);
    }
    // 一元運算子（++, --, +, -）
    // 規則有點特別：
    // 內部執行的確會提升到 int 做運算。
    // 但因為是 賦值回原來的變數，編譯器會幫你做隱含的強制轉型 (cast)，所以結果會存回 char、byte 或 short，不會報錯。

    // 算術運算子（+ - * / 等二元運算）
    // 如果運算元是 byte、short 或 char，在運算前會自動提升成 int。

    void testTwo() {
        System.out.println("【testTwo】");
        int a = 1;
        double d = 2.11;
        float f = 2.1f;

        int five = 5;
        int two = 2;

        System.out.println(a + d);
        System.out.println(a + f);
        System.out.println(five/two);

    }

    void testThree() {
        System.out.println("【testThree】");

        byte b = 12;
        short s = 13;
        Object o = b + s;
        System.out.println(o.getClass().getName());
    }

    void testFour(int a, int b) {

        int c1 = 6;
        final int c2 = 6;

        switch (a+b) {
            case 5:
            case c2:
        }

    }

    // 列出指定範圍內的質數
    void testFive() {

        Scanner sc = new Scanner(System.in);
        System.out.println("insert start:");
        int start = sc.nextInt();
        System.out.println("insert end:");
        int end = sc.nextInt();


        for (int i = start; i <= end; i++) {
            boolean isAns = true;

            for (int j = 2; j*j <= i; j++) {
                if (i%j == 0) { // 如果有額外可以整除的話
                    isAns = false;
                    break;
                }
            }
            if (isAns) {
                System.out.println(i);
            }
        }

    }

    // 使用巢狀迴圈印出 1 到 9 的九九乘法表。
    void testSix() {
        for(int x = 1; x <= 9 ; x++) {
            for (int y = 1; y <= 9; y++) {
                System.out.print(y + " * " + x + " = " + (x * y) + "\t");
            }
            System.out.println();
        }
    }

}
