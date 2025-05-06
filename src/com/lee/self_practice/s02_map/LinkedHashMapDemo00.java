package com.lee.self_practice.s02_map;

import java.util.*;

public class LinkedHashMapDemo00 {
    public static void main(String[] args) {
        Map<String, Integer> map = new LinkedHashMap<>();
        HashMap<String, Integer> hashMap = new LinkedHashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(10, 1, true);

        linkedHashMap.put("APPLE", 1);
        linkedHashMap.put("ORANGE", 2);
        linkedHashMap.put("GRAPE", 3);
        linkedHashMap.put("TOMATO", 4);
        linkedHashMap.put("BANANA", 5);

        SequencedMap<String, Integer> rever = linkedHashMap.reversed();

        System.out.println("原始＝" + linkedHashMap);
        System.out.println("反轉＝" + rever);

        rever.get("GRAPE");

        System.out.println("讀後原始＝" + linkedHashMap);
        System.out.println("讀後反轉＝" + rever);

        linkedHashMap.entrySet().iterator();

        Iterator<Map.Entry<String, Integer>> entsss = linkedHashMap.entrySet().iterator();
        while (entsss.hasNext()) {
            Map.Entry<String, Integer> entry = entsss.next();
            System.out.println(entry);
        }

//        Iterator<Map.Entry<String, Integer>> entsss02 = linkedHashMap.reversed().entrySet().iterator();
//        while (entsss02.hasNext()) {
//            Map.Entry<String, Integer> entry = entsss02.next();
//            System.out.println(entry);
//        }

    }


}
