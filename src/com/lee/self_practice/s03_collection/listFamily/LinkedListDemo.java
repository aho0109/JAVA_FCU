package com.lee.self_practice.s03_collection.listFamily;

import java.util.*;

public class LinkedListDemo {
    static void go(Collection collection) {
        String s;
        for(Iterator iterator = collection.iterator(); iterator.hasNext(); System.out.print(s + ", ")) {
            s = (String) iterator.next();
        }
    }

    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add(0, "A");
        linkedList.add(1, "B");
        linkedList.add(2, "C");
        linkedList.add(3, "D");
        linkedList.add(4, "E");
        linkedList.add(4, "F");
        linkedList.add(3, "G");

        // 遍歷依舊是透過next、prev沒錯，
        // 只是根據索引插入，會改變前後原素的next prev參考
        // 所以看起來好像變成透過index，但沒有的，依舊是next、prev
        System.out.println("放的順序\n" + "[A, B, C, D, E, F, G]");
        System.out.println("toString()的順序\n" + linkedList.toString()); // [A, B, C, G, D, F, E]

        // 語法糖的for-each
        System.out.print("for-each的順序\n" + "[");
        for (String s: linkedList) {
            System.out.print(s + ", ");
        }
        System.out.println("]"); // [A, B, C, G, D, F, E]

        // 拆開語法糖
        System.out.print("拆開語法糖for-each的順序\n" + "[");
        go(linkedList);
        System.out.println("]"); // [A, B, C, G, D, F, E]


        LinkedList<String> linkedList02 = new LinkedList<>();

        linkedList02.add("A");
        linkedList02.add("B");
        linkedList02.add("C");
        linkedList02.add("D");
        linkedList02.add("E");
        linkedList02.add("F");
        linkedList02.add("G");

        System.out.println("放的順序\n" + "[A, B, C, D, E, F, G]");
        System.out.println("toString()的順序\n" + linkedList02.toString());

        // 語法糖的for-each
        System.out.print("for-each的順序\n" + "[");
        for (String s: linkedList02) {
            System.out.print(s + ", ");
        }
        System.out.println("]");

        // 拆開語法糖
        System.out.print("拆開語法糖for-each的順序\n" + "[");
        go(linkedList02);
        System.out.println("]");



//        for (int i = 0; i < linkedList.indexOf(linkedList.peekLast()); i++) {
//            System.out.println(linkedList.indexOf(i));
//        }

        System.out.println();
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(0, "A");
        treeMap.put(1, "B");
        treeMap.put(2, "C");
        treeMap.put(5, "D");
        treeMap.put(6, "E");
        treeMap.put(3, "F");
        treeMap.put(4, "G");
        System.out.println("treeMap toString()的順序\n" + treeMap.toString());
        System.out.print("treeMap for-each的順序\n" + "[");
        for (Map.Entry<Integer, String> entry: treeMap.entrySet()) {
            System.out.print(entry.getValue() + ", ");
        }
        System.out.println("]");

    }
}
