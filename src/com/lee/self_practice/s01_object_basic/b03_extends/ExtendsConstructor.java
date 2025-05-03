package com.lee.self_practice.s01_object_basic.b03_extends;

public class ExtendsConstructor {
    public static void main(String[] args) {
        Child child = new Child();
        Child01 child01 = new Child01("發財");
        Child02 child02 = new Child02();
        Child02 child02_2 = new Child02("發財2");

        Child03 child03 = new Child03();
        child03.test();
    }
}

class Parent {
    // JAVA自動幫建立空引數建構子Parent() {};
    // 而且是絕對偷偷幫你加，除非你自己有寫非空建構子or做事的空建構子

    // 父類公開的變數，子代可以直接呼叫使用
    public int parentInt = 50;
    // 私有的就不行，要父類另提供方法，子代才能有限制的取得
    private int parentIntPrivate = 50;
}

class Child extends Parent {
    Child() {
        // JAVA自動幫建立super();
        // 而且是絕對偷偷幫你加，除非你自己寫有引數的super(...);
        System.out.println("子類建構子");
    }

    // 父類公開的變數，子代可以直接呼叫使用
    void showInt() {
        System.out.println(parentInt);
    }

    // 私有的就不行，要父類另提供方法，子代才能有限制的取得
    void showIntPrivate() {
        //System.out.println(parentIntPrivate);
    }
}


class Parent01 {
    Parent01(String s) {
        System.out.println("老爸有有引數的建構子01，引數為:" + s);
    }
}

class Child01 extends Parent01 {
    Child01(String s) {
        super(s);
        System.out.println("子類01建構子01");
    }
}

// 以下子類，我嘗試不理會父類，只寫子類的建構子
// 總之結論就是父類建構子是一定要被呼叫的，要JAVA自動super();碼自己寫super(...)
// 像我這裡沒自己寫super(...)，代表JAVA會自動幫我加super();，但Parent01又沒寫空建構子，super();沒有目標，當然就報錯
//class Child01_5 extends Parent01 {
//    Child01_5() {
//        System.out.println("子類01建構子01");
//    }
//}

class Parent02 {
    Parent02() {
        System.out.println("哎呀被發現了");
    }
    Parent02(String s) {
        System.out.println("老爸有有引數的建構子02，引數為:" + s);
    }
}

class Child02 extends Parent02 {
    Child02() {

    }
    Child02(String s) {
        super(s);
        System.out.println("子類02建構子02");
    }
}

class Child03 extends Parent02 {
    void test() {
        System.out.println("clean");
    }
}