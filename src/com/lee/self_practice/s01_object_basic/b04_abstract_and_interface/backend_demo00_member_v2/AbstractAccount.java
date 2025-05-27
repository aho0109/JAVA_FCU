package com.lee.self_practice.s01_object_basic.b04_abstract_and_interface.backend_demo00_member_v2;

import java.time.LocalDateTime;

public abstract class AbstractAccount implements Accountable {
    // 原本寫private，GPT建議protected，才是達到繼承和覆蓋
    boolean isAdmin = false;
    String userName = "";
    String email = "";
    String time = "";

    @Override
    public String toString() {
        return "【名稱】" + (this.userName != null ? this.userName: "空") + "\t" +
                "【信箱】" + (this.email != null ? this.email: "空") + "\t" +
                "【創建時間】" + this.time + "\t" +
                "【權限】" + (this.isAdmin ? "管理員": this.getClass().getSimpleName());
    }

    // 空建構子，只一定先初始建立時間
    // 訪客可用
    public AbstractAccount() {
        time = String.valueOf(LocalDateTime.parse("2021-01-01T13:40:50"));
    }

    // 全參建構子，實際給子類使用，使用this()呼叫空建，以初始化建立時間
    // 管理者、會員可用
    public AbstractAccount(String userName, String email) {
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
