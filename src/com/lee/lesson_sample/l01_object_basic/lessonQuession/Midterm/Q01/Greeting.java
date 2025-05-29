package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q01;

import java.util.Scanner;

// 請撰寫一個名為 Q01.Greeting 的 Java 類別，其中包含一個 main 方法。此程式需
// 在 console 中執行，功能如下：
// 程式啟動後提示使用者輸入姓名（可包含多個單字）。
// 使用者輸入姓名後，程式將每個單字的首字母轉為大寫，其餘字母轉為小寫（即使輸入的字母大小寫錯誤，程式也能自動修正）。
// 接著，程式將每個出現的字母根據下列規則進行編碼。
//◼ A, a → 4
//◼ E, e → 3
//◼ I, i → 1
//◼ O, o → 0
//◼ S, s → 5
//◼ T, t → 7
// 最後在 console 中輸出格式為：
// HI [格式化後的姓名]
// 請輸入您的姓名: maRy lin
// H1 M4ry L1n
public class Greeting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("請輸入您的姓名:");
        String name = input.nextLine();

    }
}
