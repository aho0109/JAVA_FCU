package com.lee.self_practice.object_basic.b03_extends.backend_demo;

class User extends Account {
    private int level;
    void postArticle() {}

    public User(String userName, String email) {
        super(userName, email);
    }
}
