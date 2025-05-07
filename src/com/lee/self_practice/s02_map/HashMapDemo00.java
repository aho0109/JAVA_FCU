package com.lee.self_practice.s02_map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapDemo00 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>(200);
        map.put("apple", 50);
        map.put("banana", 30);
        map.put("cherry", 405);
        map.put("orange", 20);
        map.put("grape", 288);
        map.put("berry", 20);
        map.put("watermelon", 60);
        map.put("mango", 159);

        System.out.println(map);
        System.out.println(map);
        System.out.println(map);
        map.entrySet();
        System.out.println("====================================");
        for (int i = 0; i < 5; i++) {
            for (String key : map.keySet()) {
                System.out.print(key + "\t");
            }
            System.out.println();
        }

    }
}
