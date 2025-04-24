package com.lee.self_practice.object_basic.b99_map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 50);
        map.put("banana", 30);
        map.put("cherry", 20);

        // void clear()
        map.clear();
        System.out.println("clear()之後: " + map);

        // put() 再加入
        map.put("apple", 50);
        map.put("banana", 30);
        map.put("cherry", 20);

        // Object clone()
        // HashMap自己實作的
        HashMap<String, Integer> cloneMap = (HashMap<String, Integer>) map.clone();
        Object cloneMap2 = map.clone();
        System.out.println("有轉型 cloneMap: " + cloneMap);
        System.out.println("無轉型 cloneMap2: " + cloneMap2);

        // boolean containsKey()
        // 判斷是否含有某個 key
        System.out.println("有 apple 嗎: " + map.containsKey("apple"));

        // boolean containsValue()
        // 判斷是否含有某個 value
        System.out.println("有值 30 嗎: " + map.containsValue(30));

        // 先複習一下
        String[] strArr = List.of("aaa", "bbb", "ccc").toArray(new String[0]);
        // List會自己判斷如果長度不夠（像 0），toArray() 會自己 new 一個長度剛好的新陣列。
        // 雖然會浪費一個空陣列(會被GC回收)，但實際上new 一個空陣列的成本超低，JVM 對這種操作優化得很好
        // 實務上結論來說，new String[]{} 是用來告訴型別，寫0方便又安全
        for (String str: strArr) {
            System.out.print("字串陣列：");
            System.out.println(str);
        }

        // entrySet()
        // Set<Map.Entry<K,V>>
        // 取得所有 entry (鍵值對)
        System.out.print("直接版：");System.out.println(map.entrySet());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("key: " + entry.getKey() + ", value: " + entry.getValue());
        }
        // HashMap 本身不是一個可以直接用 for-each 迴圈遍歷的集合，它沒有實作 Iterable 介面。
        // 所以 for (HashMap<String, Integer> ety : map) 不能這樣寫
        // 在 Java 裡，能寫 for (XXX item : 集合) 的前提是：
        // 該物件 ： 必須實作 Iterable<T> 介面，或是一個陣列。

        // get()
        // 根據 key 取值，若無回傳 null
        System.out.println("apple 的值: " + map.get("apple"));

        // V getOrDefault()
        // 取值，若無回傳預設值
        System.out.println("grape 的值(預設 0): " + map.getOrDefault("grape", 0));

        // boolean isEmpty()
        System.out.println("map 是空的嗎: " + map.isEmpty());

        // Set<K> keySet()
        // 取得所有 key
        System.out.println("所有 key: " + map.keySet());
        System.out.println(map.keySet().getClass());
        System.out.println(map.keySet().getClass().getSimpleName());

        // putIfAbsent()
        map.putIfAbsent("banana", 100);  // 已存在，不動作
        map.putIfAbsent("grape", 40);    // 新增
        System.out.println("putIfAbsent後: " + map);

        // remove(key)
        map.remove("cherry");
        System.out.println("移除 cherry 後: " + map);

        // remove(key, value)
        System.out.println("移除 apple, 100 成功嗎: " + map.remove("apple", 100));
        System.out.println("移除 apple, 50 成功嗎: " + map.remove("apple", 50));
        System.out.println("移除後: " + map);

        // replace(key, value)
        map.replace("banana", 60);
        System.out.println("banana 改為 60: " + map);

        // replace(key, oldValue, newValue)
        boolean replaced = map.replace("banana", 60, 80);
        System.out.println("banana 由 60 改 80 成功嗎: " + replaced);
        System.out.println("replace後: " + map);

        // replaceAll()
        map.replaceAll((k, v) -> v + 10);
        System.out.println("replaceAll +10: " + map);

        // size()
        System.out.println("size: " + map.size());

        // values()
        System.out.println("所有 value: " + map.values());

        // compute()
        map.compute("banana", (k, v) -> (v == null) ? 0 : v + 5);
        System.out.println("banana 加 5: " + map);

        // computeIfAbsent()
        map.computeIfAbsent("cherry", k -> 25);
        System.out.println("computeIfAbsent cherry: " + map);

        // computeIfPresent()
        map.computeIfPresent("banana", (k, v) -> v * 2);
        System.out.println("computeIfPresent banana *2: " + map);

        // merge()
        map.merge("banana", 10, (oldVal, newVal) -> oldVal + newVal);
        map.merge("apple", 15, (oldVal, newVal) -> oldVal + newVal);
        System.out.println("merge 後: " + map);

        // forEach()
        map.forEach((k, v) -> System.out.println("forEach " + k + " = " + v));
    }
}
