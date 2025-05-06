package com.lee.self_practice.s02_map.treemapPractice;

import java.util.*;

// 題目 6（進階）：依值排序 TreeMap（值的排序）
public class Practice02 {
    public static void main(String[] args) {
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Banana", 25);
        treeMap.put("Apple", 15);
        treeMap.put("Mango", 30);
        treeMap.put("Orange", 80);
        treeMap.put("Grape", 65);
        treeMap.put("Orange2", 80);
        treeMap.put("Orange3", 80);
        System.out.println(treeMap);

        test01(treeMap);
        ans01(treeMap);
    }

    // 邏輯可行，但有漏洞，要是原本entry中的value有重複，會被忽略
    static void test01(TreeMap<String, Integer> treeMapmap) {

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

    // 老寫法，使用**Collections**(有s，是類別，JAVA寫好的工具類)
    static void ans01(TreeMap<String, Integer> treeMapmap) {
        // 轉成 List
        List<Map.Entry<String, Integer>> list = new ArrayList<>(treeMapmap.entrySet());

        // 自訂排序 (依值由小到大)
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue() - o2.getValue();
            }
        });

        // 印出排序後結果
        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + "：" + entry.getValue());
        }
    }

    // 現代寫法
    static void ans02(TreeMap<String, Integer> treeMapmap) {
        // 轉成 List
        //Collection<Map.Entry<String, Integer>> list = new ArrayList<>(treeMapmap.entrySet());
        List<Map.Entry<String, Integer>> list = new ArrayList<>(treeMapmap.entrySet());


        // 匿名內部類別，自訂一個匿名Comparator，當場設計當場用
        list.sort(new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue() - o2.getValue();
            }
        });

        // 印出排序後結果
        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + "：" + entry.getValue());
        }
    }

    // 現代寫法，但不用匿名
    static void ans02_2(TreeMap<String, Integer> treeMapmap) {
        // 轉成 List
        List<Map.Entry<String, Integer>> list = new ArrayList<>(treeMapmap.entrySet());

        // 建立 ValueComparator 物件
        class ValueComparator implements Comparator<Map.Entry<String, Integer>> {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue() - o2.getValue();
            }
        }
        ValueComparator comparator = new ValueComparator();

        // 用 List 的 sort() 方法 + 自訂比較器排序 (依值由小到大)
        list.sort(comparator);

        // 印出排序後結果
        System.out.println("依 value 排序結果：");
        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + "：" + entry.getValue());
        }
    }
}


