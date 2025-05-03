package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface;

public class DemoThis {
    public static void main(String[] args) {
        NormalA normalA = new NormalA();
        normalA.interMethodB();
        System.out.println("*****************");

        System.out.println(normalA.interA);
        System.out.println(InterfaceTT.interA);
        System.out.println("*****************");

        System.out.println(normalA.abstrA);
        System.out.println("*****************");

        normalA.abstrMethodB();
        System.out.println("*****************");

        normalA.interMethodB();

    }

}

interface InterfaceTT {
    int interA = 0;

    // Java 8 之前方法只能這樣寫
    void interMethodA();

    // 8之後可以有default方法，且方法要寫本體
    // 這時若使用this，實際會指向執行期間實作的物件
    default void interMethodB() {
        System.out.println(interA);
        System.out.println(this.interA);
        System.out.println(this.getClass().getSimpleName());
    }

    // 8之後可以有static方法，且方法要寫本體
    // static方法一律無法使用this
    static void interMethodC() {
        System.out.println("介面的靜態方法");
    }

}

abstract class AbstractInterfaceTT implements InterfaceTT {
    int abstrA = 10;

    abstract void abstrMethodA();
    void abstrMethodB() {
        System.out.println(abstrA);
        System.out.println(this.abstrA);
        this.abstrA = 222;
        System.out.println(abstrA);
        System.out.println(this.abstrA);
        System.out.println(getClass().getSimpleName());
        System.out.println(this.getClass().getSimpleName());
    }
    static void abstrMethodC() {
    }

}

class NormalA extends AbstractInterfaceTT {
    int interA = 999;
    int abstrA = 1000;

    int normalA;


    @Override
    public void interMethodA() {
    }

    @Override
    void abstrMethodA() {
    }
}

class NormalB implements InterfaceTT{
    int normalB;

    @Override
    public void interMethodA() {
    }
}