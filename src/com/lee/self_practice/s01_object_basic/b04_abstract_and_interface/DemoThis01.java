package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface;

public class DemoThis01 {
    public static void main(String[] args) {
        // 建立 MyClass 的物件實例
        MyClass obj = new MyClass();

        // 透過 MyClass 的實例呼叫介面的預設方法
        // 在 defaultMethod 中使用的 this 將指向 obj 這個 MyClass 的實例
        obj.defaultMethod();

        System.out.println("\n--- 呼叫介面的靜態方法 ---");
        // 呼叫介面的靜態方法，直接使用介面名稱呼叫
        MyInterface.staticMethod();
    }
}

// 定義一個介面
interface MyInterface {

    // 介面中的抽象方法 (Java 8 之前的主要內容)
    void abstractMethod();

    // 介面中的預設方法 (Java 8 引入)
    default void defaultMethod() {
        System.out.println("--- 在介面的 defaultMethod 中 ---");
        // 在預設方法中可以使用 this 關鍵字
        // 這裡的 this 引用的是「實作 MyInterface 這個介面的物件實例」
        System.out.println("this 引用的是哪個物件的類別？ " + this.getClass().getName());
        System.out.println("使用 this 呼叫抽象方法 (實際執行的是實作類別中的實作):");
        this.abstractMethod(); // 可以使用 this 呼叫介面中定義的其他方法 (包括抽象方法和 default 方法)

        // 假設實作類別有一個自己的方法或變數，雖然在介面中不能直接訪問實作類別特有的成員，
        // 但 this 確實指向那個實作類別的實例。
        // 如果你確定實作類別會有某個方法，理論上可以透過 this 呼叫 (雖然不常見且可能導致 ClassCastException if not careful),
        // 但更安全的做法是透過介面定義的方法進行互動。
        System.out.println("--------------------------------");
    }

    // 介面中的靜態方法 (Java 8 引入)
    static void staticMethod() {
        System.out.println("--- 在介面的 staticMethod 中 ---");
        // 靜態方法屬於介面本身，不屬於任何物件實例，所以不能使用 this
        // System.out.println(this.getClass().getName()); // 這裡如果取消註解會編譯錯誤
        System.out.println("這是介面的靜態方法，不依賴於物件實例。");
        System.out.println("--------------------------------");
    }
}

// 實作 MyInterface 的類別
class MyClass implements MyInterface {

    // 實作介面中的抽象方法
    @Override
    public void abstractMethod() {
        System.out.println("MyClass 中實作的 abstractMethod 被呼叫了。");
    }

    // MyClass 可以有自己的其他方法或變數
    public void myClassMethod() {
        System.out.println("這是 MyClass 自己的方法。");
    }
}