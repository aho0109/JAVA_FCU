package com.lee.self_practice.s03_collection;

import java.util.*;

public class CollectionMethods {
    public static void main(String[] args) {
        HashSet<String> hashset = new HashSet<>();
        //hashset.addAll();
        //hashset.add();
        hashset.iterator();

        //🔹 1. boolean add(E e)
        //說明： 加入一個元素到集合中。若成功加入，回傳 true。
        Collection<String> fruits = new ArrayList<>();
        fruits.add("Apple");  // 加入一個元素 "Apple"
        System.out.println(fruits);  // [Apple]


        //🔹 2. boolean addAll(Collection<? extends E> c)
        //說明： 一次加入另一個集合中的所有元素。
        fruits.add("Apple");
        Collection<String> moreFruits = List.of("Banana", "Cherry");
        fruits.addAll(moreFruits);
        System.out.println(fruits);  // [Apple, Banana, Cherry]


        //🔹 3. void clear()
        //說明： 清空整個集合（把所有元素都移除）。
        Collection<String> fruits03 = new ArrayList<>(List.of("Apple", "Banana"));
        fruits03.clear();
        System.out.println(fruits03);  // []


        //🔹 4. boolean contains(Object o)
        //說明： 判斷集合中是否包含某個元素。
        Collection<String> fruits04 = List.of("Apple", "Banana");
        System.out.println(fruits04.contains("Apple"));  // true
        System.out.println(fruits04.contains("Mango"));  // false


        //🔹 5. boolean containsAll(Collection<?> c)
        //說明： 判斷集合中是否包含另一個集合的所有元素。
        Collection<String> fruits05 = List.of("Apple", "Banana", "Cherry");
        Collection<String> toCheck = List.of("Banana", "Cherry");
        System.out.println(fruits05.containsAll(toCheck));  // true


        //🔹 6. boolean isEmpty()
        //說明： 判斷集合是否為空。
        Collection<String> fruits06 = new ArrayList<>();
        System.out.println(fruits06.isEmpty());  // true


        //🔹 7. Iterator<E> iterator()
        //說明： 回傳一個迭代器（Iterator），可用來逐一取出元素。
        Collection<String> fruits07 = List.of("Apple", "Banana");
        Iterator<String> it = fruits07.iterator();
        while (it.hasNext()) {
            String str = it.next();
            System.out.println(str);
        }
        // Apple
        // Banana


        //🔹 8. boolean remove(Object o)
        //說明： 移除集合中與指定物件相等的第一個元素。
        Collection<String> fruits08 = new ArrayList<>(List.of("Apple", "Banana", "Apple"));
        fruits08.remove("Apple");
        System.out.println(fruits08);  // [Banana, Apple]


        //🔹 9. boolean removeAll(Collection<?> c)
        //說明： 從集合中移除所有出現在另一個集合中的元素。
        Collection<String> fruits09 = new ArrayList<>(List.of("Apple", "Banana", "Cherry"));
        fruits09.removeAll(List.of("Banana", "Cherry"));
        System.out.println(fruits09);  // [Apple]


        //🔹 10. boolean retainAll(Collection<?> c)
        //說明： 保留出現在指定集合中的元素，其餘全部移除（取交集）。
        Collection<String> fruits10 = new ArrayList<>(List.of("Apple", "Banana", "Cherry"));
        fruits10.retainAll(List.of("Banana", "Durian"));
        System.out.println(fruits10);  // [Banana]


        //🔹 11. int size()
        //說明： 回傳集合中元素的數量。
        Collection<String> fruits11 = List.of("Apple", "Banana", "Cherry");
        System.out.println(fruits11.size());  // 3


        //🔹 12. Object[] toArray()
        //說明： 把集合轉成陣列（元素型別為 Object）。
        Collection<String> fruits12 = List.of("Apple", "Banana");
        Object[] array12 = fruits12.toArray();
        System.out.println(Arrays.toString(array12));  // [Apple, Banana]


        //🔹 13. <T> T[] toArray(T[] a)
        //說明： 把集合轉成指定型別的陣列。
        Collection<String> fruits13 = List.of("Apple", "Banana");
        String[] array13 = fruits13.toArray(new String[0]);
        System.out.println(Arrays.toString(array13));  // [Apple, Banana]

    }

}
