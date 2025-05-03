package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface;

public class Demo {

}

abstract class Animal {
    int abstractClassInt = 666;
    // 抽象方法
    abstract void breath();
    // 實際方法aka完整方法
    void eat() {}
}

abstract class Mechine {
    abstract void charge();
    Mechine(){}
}

interface IFlying {
    int interfaceInt = 777;
    void fly();

    // 特殊狀況，介面的方法若要private，則必須要有方法本體{可以為空，但一定要有}
    private void fly02(){
        System.out.println("介面可以有實際方法");
    }
}

interface IMoving {
    void move();
}



class Birds extends Animal implements IFlying {
    int abstractClassInt = super.abstractClassInt;

    @Override
    void breath() {
        System.out.println("用肺呼吸");
    }

    @Override
    public void fly() {
        System.out.println("用翅膀飛");
    }

    // 繼承和實作的變數可以正常取用
    void showInt() {
        System.out.println(abstractClassInt + interfaceInt);
    }
}

class Planes extends Mechine implements IFlying {
    @Override
    public void fly() {

    }

    @Override
    void charge() {

    }
}

// 測試，抽象類別
//            繼承類別，抽象類別 yes
//            實作介面         yes
abstract class ABclass00 extends Animal implements IFlying {
    // 覆蓋父抽象類的方法
    @Override
    void eat(){}

    // 覆蓋父抽象類的方法
    public void fly(){}
}

interface Iinterface00 extends IFlying, IMoving {

}

class True00 extends ABclass00 implements Iinterface00 {
    // 一定要寫
    @Override
    void breath() {

    }
    // 一定要寫
    @Override
    public void fly() {

    }

    // 一定要寫
    @Override
    public void move() {

    }
}