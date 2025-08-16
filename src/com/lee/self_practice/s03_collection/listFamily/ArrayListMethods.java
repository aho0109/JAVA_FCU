package com.lee.self_practice.s03_collection.listFamily;

import java.util.*;

// Lis介面，有順序、可重複

// extends AbstractList<E>
// implements List<E>, RandomAccess, Cloneable, Serializable
public class ArrayListMethods {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        // add(E e) => Collection 有的方法
        fruits.add("蘋果");
        fruits.add("香蕉");
        fruits.add("橘子");

        // List 獨有：
        //✅  add(int index, E element)
        fruits.add(1, "西瓜");  // 在第 1 個位置插入"西瓜"
        System.out.println("fruits: " + fruits);  // [蘋果, 西瓜, 香蕉, 橘子]

        //✅  E get(int index)
        System.out.println("第 2 個水果：" + fruits.get(2));  // 香蕉

        //✅  E set(int index, E element)
        fruits.set(2, "鳳梨");
        System.out.println("fruits after set: " + fruits);  // [蘋果, 西瓜, 鳳梨, 橘子]

        //✅  boolean remove(int index)
        fruits.remove(0);
        System.out.println("fruits after remove: " + fruits);  // [西瓜, 鳳梨, 橘子]

        //✅  removeFirst()、removeLast()
        // 移除並回傳開頭、結尾元素

        //✅  E indexOf(Object o)
        // 回傳元素第一次出現的位置
        System.out.println("橘子的位置：" + fruits.indexOf("橘子"));  // 2

        //✅  E lastIndexOf(Object o)
        // 回傳元素最後一次出現的位置
        fruits.add("鳳梨");
        System.out.println("最後一個鳳梨的位置：" + fruits.lastIndexOf("鳳梨"));  // 3

        //✅  List<E> subList(int fromIndex, int toIndex)
        // 截取部分 List 成子 List，*****(from 含，to 不含)*****
        List<String> subFruits = fruits.subList(1, 3);
        System.out.println("擷取前fruits: " + fruits);
        System.out.println("擷取前subFruits: " + subFruits);  // [鳳梨, 橘子]

        //✅  default List<E> reversed()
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


        //✅  反轉 List 順序，回傳一個新的不可變 List，內容是原本的元素順序顛倒。
        List<String> drinks = List.of("可樂", "奶茶", "咖啡");
        List<String> reversedDrinks = drinks.reversed();
        System.out.println("原本順序：" + drinks);
        System.out.println("反轉順序：" + reversedDrinks);

        //✅  default void sort(Comparator<? super E> c)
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

        //static <E> List<E>
        //✅  copyOf(Collection<? extends E> coll)
        System.out.println("=================================");

        // AbstractList新增
        // boolean
        //✅  addAll(int index, Collection<? extends E> c)
        //✅  protected void removeRange(int fromIndex, int toIndex)
        System.out.println("=================================");

        // ArrayList新增
        //✅  void ensureCapacity(int minCapacity)
        // 確保內部陣列容量至少為指定值，避免頻繁擴容
        // 📌 👑 什麼時候該用誰？
        //如果你已經預期資料量多 → 用 ArrayList(int initialCapacity)，一開始就開好容量，效能最佳
        //如果一開始資料量不明，但中途發現需要大量資料 → 用 ensureCapacity()，一次調整容量，避免多次搬陣列

        //✅  void forEach(Consumer<? super E> action)

        // boolean
        //✅  removeIf(Predicate<? super E> filter)

        //✅   void trimToSize()
        // 將 ArrayList 的容量調整成目前元素數量，節省記憶體

        // Object
        //✅  clone()
        // 回傳淺層複製的 ArrayList 新實體，元素不複製

        /** 遍歷
         *  遍歷 ArrayList 有多種方法，以下是一些常見的方式：
         */
        // 1. 傳統方式
        for (String fruit : fruits) {
            System.out.println("水果：" + fruit);
        }
         // 1.5 使用迭代器
         ListIterator<String> iterator = fruits.listIterator();
         while (iterator.hasNext()) {
             System.out.println("水果：" + iterator.next());
         }
        // 1.8 標準不簡化的內部類別寫法
        // 這是 Java 8 之前的寫法，使用內部類別來實現迭代器。
        // 這種寫法比較冗長，但在 Java 8 之前是唯一的方式。如下：
        // for (Iterator<String> it = fruits.iterator(); it.hasNext();) {
        //     String fruit = it.next();
        //     System.out.println("水果：" + fruit);
        // }




        // 2. 使用 .forEach 方法。在 Java 8 之後才加入，主要設計就是用 lambda 表達式來傳遞行為（Consumer）。在 Java 8 之前沒有 .forEach，只能用傳統的 for 或 for-each 迴圈遍歷。
        // 2.1 使用 Lambda 表達式
        fruits.forEach(fruit -> System.out.println("水果：" + fruit));

        // 2.2 使用方法引用
        fruits.forEach(System.out::println);

        // 2.3 使用 Stream API
        // 這是 Java 8 加入的特性，可以更方便地處理
        // 集合資料。Stream API 提供了許多方法來處理集合，例如
        // 過濾、排序、映射等。
        fruits.stream()
                .filter(fruit -> fruit.startsWith("西"))
                .forEach(fruit -> System.out.println("以西開頭的水果：" + fruit));
        // 這裡使用了 Stream API 的 filter 方法來過濾出以「西」開頭的水果，
        // 然後使用 forEach 方法來遍歷這些水果並打印出來。
        // 這樣的寫法更簡潔，也更符合函數式編程的風格。

        // 2.4 使用 Stream API 的 map 方法來轉換元素
        // 這是 Java 8 加入的特性，可以更方便地處理集合資料。
        List<String> upperCaseFruits = fruits.stream()
                .map(String::toUpperCase)  // 將每個水果名稱轉換為大寫
                .toList();  // 收集成新的 List
        System.out.println("大寫水果：" + upperCaseFruits);

        // 2.5 使用 Stream API 的 filter 方法來過濾元素
        List<String> filteredFruits = fruits.stream()
                .filter(fruit -> fruit.length() > 2)  // 過濾
                .toList();  // 收集成新的 List
        System.out.println("長度大於2的水果：" + filteredFruits);

        // 2.6 使用 Stream API 的 sorted 方法來排序
        List<String> sortedFruits = fruits.stream()
                .sorted()  // 排序
                .toList();  // 收集成新的 List
        System.out.println("排序後的水果：" + sortedFruits);

        // 2.7 使用 Stream API 的 distinct 方法來去重
        List<String> distinctFruits = fruits.stream()
                .distinct()  // 去重
                .toList();  // 收集成新的 List
        System.out.println("去重後的水果：" + distinctFruits);

        // 2.8 使用 Stream API 的 limit 方法來限制元素數量
        List<String> limitedFruits = fruits.stream()
                .limit(2)  // 限制前兩個元素
                .toList();  // 收集成新的 List
        System.out.println("前兩個水果：" + limitedFruits);

        // 2.9 使用 Stream API 的 skip 方法來跳過元素
        List<String> skippedFruits = fruits.stream()
                .skip(1)  // 跳過第一個元素
                .toList();  // 收集成新的 List
        System.out.println("跳過第一個水果：" + skippedFruits);

        // 2.10 使用 Stream API 的 collect 方法來收集元素
        List<String> collectedFruits = fruits.stream()
                .collect(java.util.stream.Collectors.toList());  // 收集成新的 List
        System.out.println("收集後的水果：" + collectedFruits);
        // 這裡使用了 Stream API 的 collect 方法來收集水果，
        // 使用了 Collectors.toList() 來指定收集成 List。

        // 2.11 使用 Stream API 的 anyMatch 方法來檢查是否有符合條件的元素
        boolean hasLongFruit = fruits.stream()
                .anyMatch(fruit -> fruit.length() > 3);  // 檢查是否有長度大於 3 的水果
        System.out.println("是否有長度大於 3 的水果：" + hasLongFruit);
        // 這裡使用了 Stream API 的 anyMatch 方法來檢查是否有任何水果的長度大於 3，如果有，則返回 true，否則返回 false。

        // 2.12 使用 Stream API 的 allMatch 方法來檢查是否所有元素都符合條件
        boolean allShortFruits = fruits.stream()
                .allMatch(fruit -> fruit.length() <= 3);  // 檢查是否所有水果的長度都小於等於 3
        System.out.println("是否所有水果的長度都小於等於 3：" + allShortFruits);

        // 2.13 使用 Stream API 的 noneMatch 方法來檢查是否沒有任何元素符合條件
        boolean noLongFruits = fruits.stream()
                .noneMatch(fruit -> fruit.length() > 5);  // 檢查是否沒有任何水果的長度大於 5
        System.out.println("是否沒有任何水果的長度大於 5：" + noLongFruits);

        // 2.14 使用 Stream API 的 findFirst 方法來找到第一個符合條件的元素
        String firstLongFruit = fruits.stream()
                .filter(fruit -> fruit.length() > 3)  // 過濾
                .findFirst()  // 找到第一個符合條件的水果
                .orElse("沒有長度大於 3 的水果");  // 如果沒有找到，則返回預設值
        System.out.println("第一個長度大於 3 的水果：" + firstLongFruit);
        // 這裡使用了 Stream API 的 findFirst 方法來找到第一個長度大於 3 的水果，
        // 如果沒有找到，則返回預設值 "沒有長度大於 3 的水果"。

        // 2.15 使用 Stream API 的 findAny 方法來找到任意一個符合條件的元素
        String anyLongFruit = fruits.stream()
                .filter(fruit -> fruit.length() > 3)  // 過濾
                .findAny()  // 找到任意一個符合條件的水果
                .orElse("沒有長度大於 3 的水果");  // 如果沒有找到，則返回預設值
        System.out.println("任意一個長度大於 3 的水果：" + anyLongFruit);

        // 2.16 使用 Stream API 的 reduce 方法來聚合元素
        String concatenatedFruits = fruits.stream()
                .reduce("", (a, b) -> a + b);  // 將所有水果名稱連接起來，使用空字串作為初始值。
        System.out.println("連接後的水果名稱：" + concatenatedFruits);

        // 2.17 使用 Stream API 的 count 方法來計算元素數量
        long fruitCount = fruits.stream()
                .count();  // 計算水果數量
        System.out.println("水果數量：" + fruitCount);

        // 2.18 使用 Stream API 的 max 方法來找到最大值
        String longestFruit = fruits.stream()
                .max(Comparator.comparingInt(String::length))  // 找到最長的
                .orElse("沒有水果");  // 如果沒有找到，則返回預設值
        System.out.println("最長的水果名稱：" + longestFruit);

        // 2.19 使用 Stream API 的 min 方法來找到最小值
        String shortestFruit = fruits.stream()
                .min(Comparator.comparingInt(String::length))  // 找到最短的
                .orElse("沒有水果");  // 如果沒有找到，則返回預設值
        System.out.println("最短的水果名稱：" + shortestFruit);

        // 2.20 使用 Stream API 的 toArray 方法來轉換為陣列
        String[] fruitArray = fruits.stream()
                .toArray(String[]::new);  // 轉換為陣列
        System.out.println("轉換為陣列：" + java.util.Arrays.toString(fruitArray));
        // 這裡使用了 Stream API 的 toArray 方法來將水果
        // 轉換為陣列，使用 String[]::new 作為生成器
        // 這樣的寫法更簡潔，也更符合函數式編程
        // 的風格
        // 2.21 使用 Stream API 的 peek 方法來調試
        fruits.stream()
                .peek(fruit -> System.out.println("處理水果：" + fruit))  //
                .filter(fruit -> fruit.length() > 2)  // 過濾
                .forEach(fruit -> System.out.println("長度大於 2 的水果：" + fruit));
        // 這裡使用了 Stream API 的 peek 方法來調試
        // 在處理每個水果之前打印出來，然後使用 filter 方法過濾長度大於 2 的水果，
        // 最後使用 forEach 方法打印長度大於 2 的水果。

        // 2.22 使用 Stream API 的 flatMap 方法來展平
        List<List<String>> nestedFruits = List.of(
                List.of("蘋果", "香蕉"),
                List.of("橘子", "西瓜"),
                List.of("鳳梨", "葡萄")
        );
        List<String> flattenedFruits = nestedFruits.stream()
                .flatMap(List::stream)  // 將嵌套的 List 展平為單一 List
                .toList();  // 收集成新的 List
        System.out.println("展平後的水果：" + flattenedFruits);
        // 這裡使用了 Stream API 的 flatMap 方法來將嵌套的 List 展平為單一 List，
        // 然後使用 toList 方法來收集成新的 List。
        // 這樣的寫法更簡潔，也更符合函數式編程的風格
        // 2.23 使用 Stream API 的 collect 方法來收集元素
        List<String> collectedFruits2 = fruits.stream()
                .toList();  // 收集成新的 List
        System.out.println("收集後的水果：" + collectedFruits2);
        // 這裡使用了 Stream API 的 collect 方法來收集水果，
        // 使用了 Collectors.toList() 來指定收集成 List。
        // 這樣的寫法更簡潔，也更符合函數式編程
        // 的風格
        // 2.24 使用 Stream API 的 partitioningBy 方法來分區
        java.util.Map<Boolean, List<String>> partitionedFruits = fruits.stream()
                .collect(java.util.stream.Collectors.partitioningBy(fruit -> fruit.length() > 3));  // 根據水果長度分區
        System.out.println("分區後的水果：");
        System.out.println("長度大於 3 的水果：" + partitionedFruits.get(true));
        System.out.println("長度小於等於 3 的水果：" + partitionedFruits.get(false));
        // 這裡使用了 Stream API 的 partitioningBy 方法來根據水果長度將水果分為兩個區域，
        // 長度大於 3 的水果和長度小於等於 3 的水果，
        // 然後使用 Collectors.partitioningBy() 來收集成
        // 一個 Map，鍵是布林值，值是對應的水果 List


    }

}
