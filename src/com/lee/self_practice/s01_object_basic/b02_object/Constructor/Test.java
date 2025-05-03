package com.lee.self_practice.s01_object_basic.b02_object.Constructor;

public class Test {
    public static void main(String[] args) {
        User u1 = new User();  // 訪客
        u1.showInfo();
        System.out.println("-----------");

        User u2 = new User("alex", "1234"); // 註冊用戶
        u2.showInfo();
        System.out.println("-----------");

        User u3 = new User("admin", "abcd", "admin"); // 管理者
        u3.showInfo();
    }
}
