package com.lee.self_practice.object_basic.b04_abstract_and_interface;

public class DemoThis {
}


interface InterfaceTT {
    int interA = 0;

    void interMethodA();
    default void interMethodB() {
        this.
    }
    static void interMethodC() {}

}

abstract class AbstractInterfaceTT implements InterfaceTT {
    int abstrA;

    abstract void abstrMethodA();
    void abstrMethodB() {}

}

class NormalA extends AbstractInterfaceTT {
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