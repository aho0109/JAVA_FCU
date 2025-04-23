package com.lee.self_practice.object_basic.b99_collection.listFamily;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

// Lis介面，有順序、可重複
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();

        // add(E e) => Collection 有的方法
        fruits.add("蘋果");
        fruits.add("香蕉");
        fruits.add("橘子");

        // List 獨有：
        // add(int index, E element)
        fruits.add(1, "西瓜");  // 在第 1 個位置插入"西瓜"
        System.out.println("fruits: " + fruits);  // [蘋果, 西瓜, 香蕉, 橘子]

        // E get(int index)
        System.out.println("第 2 個水果：" + fruits.get(2));  // 香蕉

        // E set(int index, E element)
        fruits.set(2, "鳳梨");
        System.out.println("fruits after set: " + fruits);  // [蘋果, 西瓜, 鳳梨, 橘子]

        // boolean remove(int index)
        fruits.remove(0);
        System.out.println("fruits after remove: " + fruits);  // [西瓜, 鳳梨, 橘子]

        // E indexOf(Object o)
        // 回傳元素第一次出現的位置
        System.out.println("橘子的位置：" + fruits.indexOf("橘子"));  // 2

        // E lastIndexOf(Object o)
        // 回傳元素最後一次出現的位置
        fruits.add("鳳梨");
        System.out.println("最後一個鳳梨的位置：" + fruits.lastIndexOf("鳳梨"));  // 3

        // List<E> subList(int fromIndex, int toIndex)
        // 截取部分 List 成子 List，*****包含第1個索引，不包含第2個索引*****
        List<String> subFruits = fruits.subList(1, 3);
        System.out.println("擷取前fruits: " + fruits);
        System.out.println("擷取前subFruits: " + subFruits);  // [鳳梨, 橘子]

        // default List<E> reversed()
        // 用自訂的 Comparator 規則，來排序這個 List。
        //👉 特性：
        // 是 List 裡的 default method
        // 直接對原 List 排序（會改變原本 List 的順序）
        List<String> names = new ArrayList<>();
        names.add("Lisa");names.add("Bob");names.add("Andy");
        // 按字母排序
        names.sort(Comparator.naturalOrder());
        System.out.println("排序後：" + names);
        // 反向排序
        names.sort(Comparator.reverseOrder());
        System.out.println("反向排序：" + names);


        // 反轉 List 順序，回傳一個新的不可變 List，內容是原本的元素順序顛倒。
        List<String> drinks = List.of("可樂", "奶茶", "咖啡");
        List<String> reversedDrinks = drinks.reversed();
        System.out.println("原本順序：" + drinks);
        System.out.println("反轉順序：" + reversedDrinks);

        // default void sort(Comparator<? super E> c)
        // ListIterator<E> listIterator() 或 listIterator(int index)
        //                 從頭開始           從你指定的 index 開始
        List<String> items = new ArrayList<>();
        items.add("A");items.add("B");items.add("C");
        ListIterator<String> it = items.listIterator();
        System.out.println("正向走訪：");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("反向走訪：");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
        // ListIterator<E> listIterator(int index)

    }

}
