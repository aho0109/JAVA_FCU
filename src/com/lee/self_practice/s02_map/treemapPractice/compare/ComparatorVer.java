package com.lee.self_practice.s02_map.treemapPractice.compare;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class ComparatorVer {
    public static void main(String[] args) {
        // 自定義 Comparator 排序邏輯
        Comparator<StudentNoIMP> studentComparator = new Comparator<StudentNoIMP>() {
            @Override
            public int compare(StudentNoIMP s1, StudentNoIMP s2) {
                int num = s1.getSum() - s2.getSum(); // 總分升序
                int num1 = (num == 0) ? (s2.getChinese() - s1.getChinese()) : num; // 國文降序
                int num2 = (num1 == 0) ? (s2.getMath() - s1.getMath()) : num1;     // 數學降序
                int num3 = (num2 == 0) ? (s2.getEnglish() - s1.getEnglish()) : num2; // 英文降序
                int num4 = (num3 == 0) ? s1.getName().compareTo(s2.getName()) : num3; // 姓名升序
                return num4;
            }
        };
        /*
        Comparator<StudentIMP> studentComparator = (s1, s2) -> {
            int num = s1.getSum() - s2.getSum(); // 總分升序
            int num1 = num == 0 ? s2.getChinese() - s1.getChinese() : num; // 國文降序
            int num2 = num1 == 0 ? s2.getMath() - s1.getMath() : num1;     // 數學降序
            int num3 = num2 == 0 ? s2.getEnglish() - s1.getEnglish() : num2; // 英文降序
            int num4 = num3 == 0 ? s1.getName().compareTo(s2.getName()) : num3; // 姓名升序
            return num4;
        };
         */

        // 傳入 Comparator 給 TreeMap
        TreeMap<StudentNoIMP, String> studentMap = new TreeMap<>(studentComparator);

        // 新增資料
        studentMap.put(new StudentNoIMP("小明", 90, 80, 70), "A班");
        studentMap.put(new StudentNoIMP("小華", 85, 90, 75), "A班");
        studentMap.put(new StudentNoIMP("阿強", 90, 80, 70), "B班");
        studentMap.put(new StudentNoIMP("小美", 90, 85, 80), "C班");

        // 輸出資料
        for (Map.Entry<StudentNoIMP, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " 所在：" + entry.getValue());
        }
    }
}

// 保持 Student 類別簡潔，無需實作 Comparable
class StudentNoIMP {
    private String name;
    private int chinese;
    private int math;
    private int english;

    public StudentNoIMP(String name, int chinese, int math, int english) {
        this.name = name;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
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

