package com.lee.self_practice.s01_object_basic.b05_innerClass;

// 外部類別
class Outter {
    private int i = 1;
    int j = 2; // 實體變數
    static int k = 3;         // 靜態變數


    Outter() {
        System.out.println("我是Outter的建構子");
    }

    // 內部類別
    class Inner {
        int j = 4;
        int k = 5;  // 遮蓋了外部變數 j、k
        static int m = 11;

        Inner() {
            System.out.println("我是Inner的建構子");
        }

        void print() {
            System.out.println("我是Inner的方法");
        }
    }

    // ****這裡是外部類別的方法****
    void callInner() {
        Inner in = new Inner();  // ****在外部類別的方法中, 必須先建立內部物件****
        in.print();              // 然後才能用它來呼叫內部類別的方法
    }
}

public class InnerClass {
    public static void main(String[] argv) {
        Outter or = new Outter();         // 建立外部物件
        System.out.println();

        or.callInner();                   // 呼叫外部物件的方法
        System.out.println();

        Outter.Inner ir = or.new Inner(); // 用外部物件建立內部物件
        System.out.println();

        ir.print();
    }
}

