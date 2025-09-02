package com.lee.self_practice.s100;

import com.sun.jdi.Value;

public class PlayGround0902 {

    public static void main(String[] args) {
        PlayGround0902 playGround0902 = new PlayGround0902();
        playGround0902.testOne();
    }

    void testOne() {
        char a = 'Z'; // Z 在 ASCII 中代表 90
        char b = 'Z';

        a++; // 90++

        System.out.println(a);
        System.out.println(b + 1);
        System.out.println(a + 1);
    }
    // 一元運算子（++, --, +, -）
    // 規則有點特別：
    // 內部執行的確會提升到 int 做運算。
    // 但因為是 賦值回原來的變數，編譯器會幫你做隱含的強制轉型 (cast)，所以結果會存回 char、byte 或 short，不會報錯。

    // 算術運算子（+ - * / 等二元運算）
    // 如果運算元是 byte、short 或 char，在運算前會自動提升成 int。

}
