package com.lee.self_practice.s02_map.treemapPractice;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
// 題目 6（進階）：依值排序 TreeMap（值的排序）
public class Practice02 {
    public static void main(String[] args) {
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Banana", 25);
        treeMap.put("Apple", 15);
        treeMap.put("Mango", 30);
        treeMap.put("Orange", 80);
        treeMap.put("Grape", 65);
        System.out.println(treeMap);

        test01(treeMap);
    }

    static void test01(TreeMap<String, Integer> treeMapmap) {

        // 題目 6（進階）：依值排序 TreeMap（值的排序）
        TreeMap<Integer, String> newTreeMap = new TreeMap<>();
        TreeMap<String, Integer> cloneTree = (TreeMap<String, Integer>) treeMapmap.clone();

        for (Map.Entry ent: treeMapmap.entrySet()) {
            Map.Entry<String, Integer> maxE = cloneTree.firstEntry();
            String maxString = maxE.getKey();
            int maxInt = maxE.getValue();
            newTreeMap.put(maxInt, maxString);
            cloneTree.pollFirstEntry();
        }

        //System.out.println(arrayList);
        System.out.println(newTreeMap);

    }
}


