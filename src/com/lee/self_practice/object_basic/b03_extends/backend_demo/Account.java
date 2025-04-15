package com.lee.self_practice.object_basic.b03_extends.backend_demo;

import java.time.LocalDateTime;

class Account {
    private final boolean isAdmin = false;
    private String userName;
    private String email;
    private final String time;

    // 空建構子，只一定先初始建立時間
    public Account() {
        this.time = String.valueOf(LocalDateTime.parse("2021-01-01T13:40:50"));
    }

    // 全建構子，實際給子類使用，使用this()呼叫空建，以初始化建立時間
    public Account(String userName, String email) {
        this();
        this.userName = userName;
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getTime() {
        return time;
    }
}
