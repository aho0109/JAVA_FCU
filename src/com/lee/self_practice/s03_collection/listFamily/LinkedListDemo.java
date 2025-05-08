package com.lee.self_practice.s03_collection.listFamily;

import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add(0, "A");
        linkedList.add(1, "B");
        linkedList.add(2, "C");
        linkedList.add(3, "D");
        linkedList.add(4, "E");
        linkedList.add(4, "F");
        linkedList.add(3, "G");

        System.out.println("放的順序\n" + "[A, B, C, D, E, F, G]");
        System.out.println("toString()的順序\n" + linkedList.toString());

        System.out.print("for-each的順序\n" + "[");
        for (String s: linkedList) {
            System.out.print(s + ", ");
        }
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
        System.out.println("toString()的順序\n" + treeMap.toString());
        System.out.print("for-each的順序\n" + "[");
        for (Map.Entry<Integer, String> entry: treeMap.entrySet()) {
            System.out.print(entry.getValue() + ", ");
        }
        System.out.println("]");

    }
}
