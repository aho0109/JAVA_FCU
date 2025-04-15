package com.lee.self_practice.object_basic.b03_extends.backend_demo;

class Admin extends Account {
    private final boolean isAdmin = true;
    void deleteArticle(Article article) {
        article = null;
    }

    // 帶參建構子，用來初始化
    public Admin(String userName, String email) {
        super(userName, email);
    }
}