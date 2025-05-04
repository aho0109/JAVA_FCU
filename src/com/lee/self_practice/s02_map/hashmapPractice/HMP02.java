package com.lee.self_practice.s02_map.hashmapPractice;
// 班級成績管理系統，請設計一個簡易的成績管理系統，儲存學生姓名對應成績，並能：
// 新增學生與分數
// 查詢指定學生的分數
// 移除指定學生資料
// 列出所有學生資料

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

// 提示：用 HashMap<String, Integer>
// put() 新增、get() 查詢、remove() 移除、entrySet()、keySet() 列出全部
public class HMP02 {
    public static void main(String[] args) {
        SchoolSystem schoolSystem = new SchoolSystem();

        Scanner scanner = new Scanner(System.in);
        System.out.println("輸入一:新增學生與分數");
        System.out.println("輸入二:列出所有學生資料");
        System.out.println("輸入三:查詢指定學生的分數");
        System.out.println("輸入四:移除指定學生資料");
        System.out.println("輸入END:結束程序");

        while (true) {
            String request = scanner.nextLine();
            if (request.equals("END")) {
                System.out.println("感謝使用，再見");
                break;
            } else {
                switch (request) {
                    case "一":
                        schoolSystem.insert();
                        break;
                    case "二":
                        System.out.println(schoolSystem.show());
                        break;
                    case "三":
                        System.out.println("請輸入欲查詢之學生姓名");
                        String strRead = scanner.nextLine();
                        schoolSystem.showStuScore(strRead);
                        break;
                    case "四":
                        System.out.println("請輸入欲刪除之學生姓名");
                        String strDelete = scanner.nextLine();
                        schoolSystem.removeStu(strDelete);
                        break;
                }
            }
        }
    }

}

class SchoolSystem {
    Map<String, Integer> stuScoreMap = new HashMap();

    void insert() {
        Scanner scanner = new Scanner(System.in);
        boolean isEnd = false;
        while (!isEnd) {
            System.out.println("輸入學生姓名，成績(兩者間控一格)，輸入END結束");
            String temp = scanner.nextLine();
            if (temp.equals("END")) {
                break;
            } else {
                String[] stuNameAndScore = temp.split("\\s+");
                stuScoreMap.put(stuNameAndScore[0], Integer.parseInt(stuNameAndScore[1]));
            }
        }
    }

    // 顯示所有學生和成績
    Set show() {
       return stuScoreMap.entrySet();
    }

    // 顯示學生成績
    void showStuScore(String str) {
        System.out.println(stuScoreMap.get(str));
    }

    // 移除學生資料
    void removeStu(String str) {
        stuScoreMap.remove(str);
        System.out.println("以刪除 " + str + " 資料");
    }
}