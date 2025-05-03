package com.lee.self_practice.s02_map.hashmapPractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// 請寫一段 Java 程式，輸入一個字串，利用 HashMap 統計該字串中每個字元出現的次數，並輸出結果。
//範例輸入：apple
// a 出現 1 次     p 出現 2 次    l 出現 1 次    e 出現 1 次
public class P01 {

    public static void main(String[] args) {
        test01();
        ans();
    }

    static void test01() {
        HashMap<Character, Integer> hashMap = new HashMap();
        String str = "apple";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (hashMap.containsKey(c)) {
                hashMap.replace(c, hashMap.get(c)+1);
            } else {
                hashMap.put(c, 1);
            }
        }
        for (Map.Entry hm: hashMap.entrySet()) {
            System.out.println(hm.getKey() + "出現" + hm.getValue() + "次");
        }

    }

    static void ans() {
        Scanner scanner = new Scanner(System.in);  // 建立輸入物件
        System.out.print("請輸入字串：");
        String input = scanner.nextLine();  // 讀取使用者輸入的字串

        HashMap<Character, Integer> map = new HashMap<>();  // 建立字元對應次數的 HashMap

        // 逐一檢查字串中的每個字元
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);  // 取出第 i 個字元

            // 如果該字元已經存在於 map 中，就把次數加 1，否則設定為 1
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        // 輸出結果
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " 出現 " + entry.getValue() + " 次");
        }
    }


}
