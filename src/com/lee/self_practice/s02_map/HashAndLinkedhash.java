package com.lee.self_practice.s02_map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class HashAndLinkedhash {
    public static void main(String[] args) {
        HashMap<String, Integer> hashMap = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(200);

        hashMap.put("石油王", 40);
        hashMap.put("小向", 65);
        hashMap.put("又綱", 19);
        hashMap.put("Y老師", 37);
        hashMap.put("板桑", 55);
        System.out.println(hashMap.entrySet());
        System.out.println(hashMap.entrySet().iterator());
        System.out.println(hashMap.entrySet().iterator().next()); // node陣列[0]的資料
        System.out.println(hashMap.entrySet().iterator().hasNext());
        // 用Iterator<Map.Entry<K,V>>型別接收 ---> 實際返回EntryIterator物件（有繼承HashIterator）

        linkedHashMap.put("石油王", 40);
        linkedHashMap.put("小向", 65);
        linkedHashMap.put("又綱", 19);
        linkedHashMap.put("Y老師", 37);
        linkedHashMap.put("板桑", 55);
        System.out.println(linkedHashMap.entrySet());

        System.out.println(linkedHashMap.entrySet().iterator()); //Iterator<Map.Entry<K,V>> ---> 實際返回LinkedEntryIterator物件
        System.out.println(linkedHashMap.entrySet().iterator().next());
        System.out.println(linkedHashMap.entrySet().iterator().hasNext());

        Iterator<Map.Entry<String, Integer>> entryIterator = hashMap.entrySet().iterator(); // node()
    }
}
