package com.lee.self_practice.s02_map;

import java.util.Comparator;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        SequencedMap<String, Integer> treemap00 = new TreeMap<>();
        SortedMap<String, Integer> treemap01 = new TreeMap<>();
        TreeMap<String, Integer> treeMap99 = new TreeMap<>();


        treeMap99.put("apple", 50);
        treeMap99.put("banana", 30);
        treeMap99.put("cherry", 70);

        // Comparator<? super K> comparator()
        // 回傳用來排序鍵的 Comparator，如果是用鍵的自然排序，則回傳 null，讓你知道目前這個 Map 是用什麼方式排序的
        // 如果鍵的型別有實作 Comparable 介面，就會用它的 compareTo() 方法來排序，aka自然順序（natural ordering）。
        // 例如：String、Integer、Double 都實作了 Comparable
        // String 會用字典順序，Integer 會用數值大小
        // 如果你想自訂排序方式，可以在建立 TreeMap 或其他 SortedMap 實作時，傳入自訂的 Comparator。
        System.out.println(treeMap99.comparator()); // 自然
        TreeMap<String, Integer> treeMap88 = new TreeMap<>(Comparator.reverseOrder()); // 改用特定Comparator
        System.out.println(treeMap88.comparator().getClass().getSimpleName());

    }

}
