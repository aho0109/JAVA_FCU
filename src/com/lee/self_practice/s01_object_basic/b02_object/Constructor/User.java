package com.lee.self_practice.s01_object_basic.b02_object.Constructor;

public class User {
    String username;
    String password;
    String role;

    // 建構子1：完整建構子（最底層邏輯）
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
        System.out.println("使用完整建構子");
    }

    // 建構子2：只給帳號密碼，預設角色是 user → 呼叫建構子1
    public User(String username, String password) {
        this(username, password, "user");
        System.out.println("使用帳號密碼建構子");
    }

    // 建構子3：訪客帳號，不給任何東西 → 呼叫建構子2
    public User() {
        this("guest", "", "guest");
        System.out.println("使用訪客建構子");
    }

    public void showInfo() {
        System.out.println("帳號: " + username);
        System.out.println("密碼: " + password);
        System.out.println("角色: " + role);
    }
}
