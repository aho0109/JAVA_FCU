package com.lee.self_practice.s02_map.treemapPractice.compare;

import java.util.TreeMap;
import java.util.Map;

public class ComparableVer {
    // 測試用主程式
    public static void main(String[] args) {
        // 建立 TreeMap，key 是 Student，value 是字串（可以是班級、備註之類）
        TreeMap<StudentIMP, String> studentMap = new TreeMap<>();

        // 新增資料
        studentMap.put(new StudentIMP("小明", 90, 80, 70), "A班");
        studentMap.put(new StudentIMP("小華", 85, 90, 75), "A班");
        studentMap.put(new StudentIMP("阿強", 90, 80, 70), "B班");
        studentMap.put(new StudentIMP("小美", 90, 85, 80), "C班");

        // 輸出結果（按照自定義排序好的順序）
        for (Map.Entry<StudentIMP, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " 所在：" + entry.getValue());
        }
    }
}

// 實作Comparable版本
class StudentIMP implements Comparable<StudentIMP> {
    private String name;
    private int chinese;
    private int math;
    private int english;

    // 建構子
    public StudentIMP(String name, int chinese, int math, int english) {
        this.name = name;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    @Override
    public int compareTo(StudentIMP s1) {
        // 總分升序
        int num = this.getSum() - s1.getSum();
        // 總分相同，國文分數降序
        int num1 = num == 0 ? s1.getChinese() - this.getChinese() : num;
        // 再比數學分數降序
        int num2 = num1 == 0 ? s1.getMath() - this.getMath() : num1;
        // 再比英文分數降序
        int num3 = num2 == 0 ? s1.getEnglish() - this.getEnglish() : num2;
        // 都相同的話，姓名升序
        int num4 = num3 == 0 ? this.getName().compareTo(s1.getName()) : num3;
        return num4;
    }

    public String getName() {
        return name;
    }

    public int getChinese() {
        return chinese;
    }

    public int getMath() {
        return math;
    }

    public int getEnglish() {
        return english;
    }

    public int getSum() {
        return chinese + math + english;
    }

    @Override
    public String toString() {
        return "學生：" + name + " 國文：" + chinese + " 數學：" + math + " 英文：" + english + " 總分：" + getSum();
    }
}


