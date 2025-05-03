package com.lee.self_practice.s01_object_basic.b05_innerClass;

public class innerClass02 {
    public static void main(String[] args) {
        Outer outer = new Outer();  // 只會跑 Outer 的流程
        //Outer.Inner inner = outer.new Inner();  // 額外寫才會跑 Inner 的流程，這是標準寫法(外部使用時)
    }
}

class Outer {
    {print("【2】Outer 區塊");}

    int a = print("【1】Outer 變數");

    Outer() {
        print("【3】Outer 建構子");
    }

    class Inner {
        int b = print("Inner 變數");
        {print("Inner 區塊");}
        Inner() {
            print("Inner 建構子");
        }
    }

    int print(String msg) {
        System.out.println(msg);
        return 0;
    }

    void callInner() {

    }
}
