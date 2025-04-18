package com.lee.self_practice.object_basic.b03_extends;

public class Extands_Order {

}

class Member {
    int level = 10;

    Member() {
        this.level = 20;
    }
}

class NormalMemeber extends Member{
    int level = super.level;

    void test() {
        System.out.println(a+b);
    }

    // int cUp = a + b; // 所有的變數寫在哪都沒差，但變數間的順序有差
    int a = 1;
    int b = 2;
    int cDown = a + b;
}

class VipMember extends NormalMemeber{
    int level =
}