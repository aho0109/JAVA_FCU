package com.lee.self_practice.s04_cm.shopping_demo00;

public abstract class AbstractAdmin extends Account {
    boolean isAdmin = true;

    public AbstractAdmin(String userName, String email) {
        super(userName, email);
    }

    boolean isAdmin() {
        return isAdmin;
    }

    @Override
    public String toString() {
        return "【名稱】" + (getUserName() != null ? getUserName(): "空") + "\t" +
                "【信箱】" + (getEmail() != null ? getEmail(): "空") + "\t" +
                "【創建時間】" + getTime() + "\t" +
                "【權限】" + (isAdmin() ? "管理員": this.getClass().getSimpleName());
    }
}
