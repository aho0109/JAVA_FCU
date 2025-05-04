package com.lee.self_practice.s02_map.hashmapPractice;
// 班級成績管理系統，請設計一個簡易的成績管理系統，儲存學生姓名對應成績，並能：
// 新增學生與分數
// 查詢指定學生的分數
// 移除指定學生資料
// 列出所有學生資料
// 提示：用 HashMap<String, Integer>
// put() 新增、get() 查詢、remove() 移除、entrySet()、keySet() 列出全部

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class HMP02_Ver02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 改一下，讓schoolSystem可以使用這裡宣告的scanner
        SchoolSystemV02 schoolSystem = new SchoolSystemV02(scanner);

        schoolSystem.printMenu();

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
                        schoolSystem.showB();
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

class SchoolSystemV02 {
    // 哪裡使用Scanner就那裡宣告，「誰開的資源誰關閉」
    // 主要使用地方不是這裡，但這裡需要，那就讓此類的建構子發揮作用
    Scanner scanner;
    SchoolSystemV02(Scanner scan) {
        this.scanner = scan;
    }

    // Map 宣告型態要明確化（泛型）
    // 因為沒寫的話，Map 預設是原始型別（raw type），容易產生型別安全問題，Java 編譯器也會跳警告。
    Map<String, Integer> stuScoreMap = new HashMap<>();

    // 顯示操作說明
    void printMenu() {
        System.out.println("輸入一:新增學生與分數");
        System.out.println("輸入二:列出所有學生資料");
        System.out.println("輸入三:查詢指定學生的分數");
        System.out.println("輸入四:移除指定學生資料");
        System.out.println("輸入END:結束程序");
    }

    // 新增
    // 多了錯誤檢查
    void insert() {
        while (true) {
            System.out.println("輸入學生姓名，成績(兩者間控一格)，輸入END結束");
            String temp = scanner.nextLine();
            if (temp.equals("END")) {
                break;
            } else {
                String[] stuNameAndScore = temp.split("\\s+");
                if (stuNameAndScore.length == 2) {
                    try {
                        String name = stuNameAndScore[0];
                        int score = Integer.parseInt(stuNameAndScore[1]);
                        stuScoreMap.put(name, score);
                    } catch (NumberFormatException e) {
                        System.out.println("成績輸入無效，請輸入有效數字。");
                    }
                }
            }
        }
    }

    // 顯示所有學生和成績
    // 避免 raw type
    // 呼叫端就能明確知道這個 Set 裡面裝的是 Map.Entry<String, Integer>，可讀性與安全性更好。
    Set<Map.Entry<String, Integer>> show() {
        return stuScoreMap.entrySet();
    }

    // 顯示友善版
    void showB() {
        if (stuScoreMap.isEmpty()) {
            System.out.println("目前無任何學生資料");
        } else {
            for (Map.Entry<String, Integer> entry : stuScoreMap.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    // 顯示學生成績
    // 加上 containsKey() 檢查
    void showStuScore(String str) {
        if (stuScoreMap.containsKey(str)) {
            System.out.println(str + " 的成績是: " + stuScoreMap.get(str));
        } else {
            System.out.println("查無此學生資料");
        }
    }

    // 移除學生資料
    // 確認是否存在再移除
    // remove(key, value)則是會判斷 key 和 value 都符合才會刪除
    // 避免別人或其他程式先改過資料，例如多執行緒環境
    void removeStu(String str) {
        if (stuScoreMap.containsKey(str)) {
            stuScoreMap.remove(str);
            System.out.println("已刪除 " + str + " 資料");
        } else {
            System.out.println("查無此學生資料");
        }
    }

}