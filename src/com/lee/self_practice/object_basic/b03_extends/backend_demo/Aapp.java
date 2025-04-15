package com.lee.self_practice.object_basic.b03_extends.backend_demo;

import java.time.LocalDateTime;
// 作法與要求
// 請建立一個父類別 Account，並將共用的欄位與方法放進去
// 子類別 User, Admin, Guest 要繼承 Account
// Guest 雖然繼承 Account，但你要想辦法覆寫（Override）或調整內容，讓它沒有 email 跟 createdAt 的實例屬性
// 每個類別寫一個方法，印出該帳號的資訊（使用 toString()）
// 最後請你在 main() 方法中，建立三種帳號物件，並呼叫各自的功能方法（例如 user.postArticle()）
public class Aapp {
    public static void main(String[] args) {
        Guest guest = new Guest();
        System.out.println(guest.getUserName());
        System.out.println(guest.getEmail());
        System.out.println(guest.getTime());

        Article article001 = new Article();
        System.out.println(article001);
        Admin admin001 = new Admin("管理員一號", "這是信箱");
        admin001.deleteArticle(article001);
        System.out.println(article001 == null ? "文章已刪除": article001);
    }
}







