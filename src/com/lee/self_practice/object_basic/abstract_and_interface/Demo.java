package com.lee.self_practice.object_basic.abstract_and_interface;

public class Demo {

}

abstract class Animal {
    abstract void breath();
    void eat() {}
}

abstract class Mechine {
    abstract void charge();
}

interface IFlying {
    void fly();
}

interface IMoving {
    void move();
}



class Birds extends Animal implements IFlying {
    @Override
    void breath() {
        System.out.println("用肺呼吸");
    }

    @Override
    public void fly() {
        System.out.println("用翅膀飛");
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