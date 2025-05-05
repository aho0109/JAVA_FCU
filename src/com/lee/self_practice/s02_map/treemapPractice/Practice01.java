package com.lee.self_practice.s02_map.treemapPractice;

import com.sun.source.tree.Tree;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

// 題目 1：基本新增與走訪
// 建立一個 TreeMap，加入以下資料，然後依照鍵值遞增順序印出所有鍵與值。
//        "Banana"	25
//        "Apple"	15
//        "Mango"	30
// 題目 2：找出最小與最大鍵
public class Practice01 {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Banana", 25);
        map.put("Apple", 15);
        map.put("Mango", 30);
        map.put("Orange", 30);
        map.put("Grape", 30);
        TreeMap<String, Integer> treeMapmap = new TreeMap<>();
        treeMapmap.put("Banana", 25);
        treeMapmap.put("Apple", 15);
        treeMapmap.put("Mango", 30);
        treeMapmap.put("Orange", 30);
        treeMapmap.put("Grape", 30);

        // 題目 1：基本新增與走訪
        System.out.println(map.entrySet());
        for (Map.Entry ent: map.entrySet()) {
            System.out.println(ent.getKey() + "=" + ent.getValue());
        }

        // 題目 2：找出最小與最大鍵
        String firstKey = treeMapmap.firstEntry().getKey();
        int firstValue = treeMapmap.firstEntry().getValue();
        System.out.println("最大鍵值對:" + firstKey + "=" + firstValue );

        // 題目 4：取出範圍內的鍵值
        // 請找出 鍵值在 "A" 到 "C"（不含 C）之間 的所有資料。
        NavigableMap<String, Integer> tempSub = treeMapmap.subMap("A", true, "C", false);
        System.out.println(tempSub);
        for (Map.Entry ent: tempSub.entrySet()) {
            System.out.println(ent.getKey() + "=" + ent.getValue());
        }

    }
}
