package com.lee.self_practice.s01_object_basic.b05_innerClass;

public class InnerClass00 {
    public static void main(String[] args) {
        Outsidee outsidee = new Outsidee();

        // 非靜態內部類別
        Outsidee.Insidee insidee = new Outsidee().new Insidee();
        insidee.inMethod();

        // 靜態內部類別
        //StaticInsidee.inStaMethod();
        Outsidee.StaticInsidee.inStaMethod();
    }
}

class Outsidee {
    static int outA = 1;
    int outB = 2;

    class Insidee {
        static int inA = 21;
        int inB = 22;
        void inMethod() {
            // 這是"實例方法"，所以this能正常撰寫，編譯會過
            System.out.println(this.getClass().getSimpleName() + "的非靜態內部方法");
        }
        static void inStaMethod() {
            // 這是"靜態方法"，編譯時this無對象能指，故報錯
            //System.out.println(this.getClass().getSimpleName() + "靜態內部方法");
            System.out.println("靜態內部方法");
            System.out.println(outA);
            //System.out.println(outB); 不能
        }
    }

    static class StaticInsidee {
        static int staInA = 51;
        int staInB = 52;
        void inMethod() {
            System.out.println(this.getClass().getSimpleName() + "的非靜態內部方法");
        }
        static void inStaMethod() {
            // 這個類別是static，只是代表載入期間會將資訊存在記憶體，***不是產生物件***
            // 理所當然就無法撰寫this
            //System.out.println(this.getClass().getSimpleName() + "靜態內部方法");
            System.out.println("靜態內部方法");
            System.out.println(staInA);
            //System.out.println(staInB); 不能

        }
    }
}