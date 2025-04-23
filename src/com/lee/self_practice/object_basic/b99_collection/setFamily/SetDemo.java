package com.lee.self_practice.object_basic.b99_collection.setFamily;

// 不允許重複元素，加入相同值會被忽略。
// 元素的判斷是否重複，是透過 equals() 和 hashCode() 這兩個方法。

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {

      //✅ add(E e)
      //用途：將元素 e 加入集合中。若集合中已存在這個元素，則不加入（回傳 false）。
        Set<String> set = new HashSet<>();
        set.add("apple");   // true，加入成功
        set.add("banana");  // true，加入成功
        set.add("apple");   // false，因為已經有 "apple" 了
        System.out.println(set); // [banana, apple]（順序不保證）

      //✅ addAll(Collection<? extends E> c)
      //用途：把另一個集合中的所有元素加入本集合（會忽略重複的）。
        Set<String> set1 = new HashSet<>();
        set1.add("apple");
        Set<String> set2 = new HashSet<>();
        set2.add("banana");
        set2.add("apple");
        set1.addAll(set2);
        System.out.println(set1); // [banana, apple]

      //✅ void clear()
      //用途：清空集合中的所有元素。
        Set<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.clear(); // 移除所有元素
        System.out.println(numbers); // []

      //✅ boolean contains(Object o)
      //用途：檢查集合中是否包含某個元素。
        Set<String> setcon = new HashSet<>();
        set.add("apple");
        System.out.println(setcon.contains("apple"));  // true
        System.out.println(setcon.contains("orange")); // false

      //✅ boolean containsAll(Collection<?> c)
      //用途：檢查集合中是否包含另一個集合的所有元素。
        Set<String> setconA = new HashSet<>(List.of("apple", "banana", "cherry"));
        Set<String> testconA = new HashSet<>(List.of("banana", "cherry"));
        System.out.println(setconA.containsAll(testconA)); // true

      //✅ boolean equals(Object o)
      //用途：比較兩個集合是否元素相同（內容相同即可、順序不重要）。
        Set<String> aeq = new HashSet<>(List.of("x", "y"));
        Set<String> beq = new HashSet<>(List.of("y", "x"));
        System.out.println(aeq.equals(beq)); // true

      //✅ boolean isEmpty()
      //用途：檢查集合是否為空。
        Set<String> emptySet = new HashSet<>();
        System.out.println(emptySet.isEmpty()); // true

      //✅ iterator()
      //用途：取得一個 Iterator，可以用來逐一走訪(遍歷)集合中的元素（通常用 for-each 也可以）。
        Set<String> fruits = new HashSet<>(List.of("apple", "banana"));
        Iterator<String> it = fruits.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

      //✅ boolean remove(Object o)
      //用途：移除指定的元素（如果存在的話）。
        Set<String> setrmv = new HashSet<>(List.of("apple", "banana"));
        set.remove("apple");
        System.out.println(setrmv); // [banana]

      //✅ boolean removeAll(Collection<?> c)
      //用途：移除集合中與指定集合相同的元素。
        Set<String> setrmvA = new HashSet<>(List.of("apple", "banana", "cherry"));
        Set<String> toRemove = new HashSet<>(List.of("banana", "cherry"));
        set.removeAll(toRemove);
        System.out.println(setrmvA); // [apple]

      //✅ boolean retainAll(Collection<?> c)
      //用途：保留和另一個集合交集的元素，移除其他不相同的元素。
        Set<String> setrtnA = new HashSet<>(List.of("apple", "banana", "cherry"));
        Set<String> toKeep = new HashSet<>(List.of("banana", "cherry"));
        set.retainAll(toKeep);
        System.out.println(setrtnA); // [banana, cherry]

      //✅ int size()
      //用途：回傳集合中元素的數量。
        Set<String> setSZ = new HashSet<>(List.of("a", "b", "c"));
        System.out.println(setSZ.size()); // 3

      //✅ Object[] toArray()
      //✅ <T> T[] toArray(T[] a)
      //用途：將集合轉換成陣列。
        Set<String> setArr = new HashSet<>(List.of("apple", "banana"));
        Object[] array = setArr.toArray(); // 回傳 Object 陣列
      //指定型別
        String[] arr = set.toArray(new String[0]);
        System.out.println(Arrays.toString(arr)); // [banana, apple]

      //✅ int hashCode()
      //回傳這個集合的雜湊值，常搭配 equals() 使用。
        Set<String> setHash = new HashSet<>(List.of("apple", "banana"));
        System.out.println(setHash.hashCode()); // 數字，代表內容的哈希值

        //✅ static <E> Set<E>.     Set.copyOf(Collection<? extends E> coll)
        // 這是 Java 10 加入的新方法，用來：
        // 根據傳入的集合建立「不可變的 Set」，裡面內容會是傳入集合的複製，但不能再修改！
        List<String> list = List.of("apple", "banana", "cherry");
        Set<String> copySet = Set.copyOf(list);
        System.out.println(copySet); // [apple, banana, cherry]
        //copySet.add("orange"); // 錯誤：UnsupportedOperationException
















    }
}
