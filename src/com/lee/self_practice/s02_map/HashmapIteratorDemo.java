package com.lee.self_practice.s02_map;

import java.util.HashMap;
import java.util.Map;

public class HashmapIteratorDemo {
    public static void main(String[] args) {
        // 建立一個 HashMap，key 是字串，value 是整數
        Map<String, Integer> map = new HashMap<>();

        // 放入資料
        map.put("A", 100);
        map.put("B", 200);
        map.put("C", 300);

        // 方法一：for-each 搭配 entrySet()，一次取出 key 和 value
        System.out.println("方式一：透過 entrySet()");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("key: " + entry.getKey() + ", value: " + entry.getValue());
        }

        // 方法二：for-each 搭配 keySet()，透過 key 去取 value
        System.out.println("方式二：透過 keySet()");
        for (String key : map.keySet()) {
            System.out.println("key: " + key + ", value: " + map.get(key));
        }

        // 方法三：for-each 搭配 values()，只取 value
        System.out.println("方式三：透過 values()");
        for (Integer value : map.values()) {
            System.out.println("value: " + value);
        }

        // 三種 CollectionView 都是靠各自的 Iterator，Iterator 都繼承 HashIterator，起點都是 index=0
        //👉 從 table[0] 開始找第一個不為 null 的 Node
        //👉 依照不同 Iterator 類型決定要回傳 key、value 還是整個 Map.Entry
        // 所以都可以:node陣列[0]開始遍歷，[0]結束就換[1]，一直下去
    }
}


