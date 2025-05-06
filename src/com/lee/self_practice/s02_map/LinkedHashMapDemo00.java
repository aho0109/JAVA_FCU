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

        /******************************************************************************************/

        // 常用，使用泛型
        Iterator<Map.Entry<String, Integer>> entsss = linkedHashMap.entrySet().iterator();
        while (entsss.hasNext()) {
            Map.Entry<String, Integer> entry = entsss.next();
            System.out.println(entry);
        }

        // 在for-each迴圈中使用entries來遍歷
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet ()) {
            System.out.println ("Key = " + entry.getKey () + ", Value = " + entry.getValue ()) ;
        }

        // 在for-each迴圈中遍歷keys或values
        //遍历map中的键
        for (String key : linkedHashMap.keySet ()) {
            System.out.println("Key = " + key);
        }
        //遍历map中的值
        for (Integer value : linkedHashMap.values ()) {
            System.out.println("Value = " + value);
        }

        // 不使用泛型
        Iterator entries = map.entrySet().iterator();
        while (entries.hasNext ()) {
            Map.Entry entry = (Map.Entry) entries.next();
            Integer key = (Integer) entry.getKey();
            Integer value = (Integer) entry.getValue();
            System.out.println("Key = " + key + ", Value = " + value);
        }


//        Iterator<Map.Entry<String, Integer>> entsss02 = linkedHashMap.reversed().entrySet().iterator();
//        while (entsss02.hasNext()) {
//            Map.Entry<String, Integer> entry = entsss02.next();
//            System.out.println(entry);
//        }

    }


}
