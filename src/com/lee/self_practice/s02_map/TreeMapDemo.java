package com.lee.self_practice.s02_map;

import java.util.*;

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

        //1. Map.Entry<K, V> ceilingEntry(K key)
        //功能: 返回與給定鍵大於或等於該鍵的最小鍵對應的鍵值映射，若不存在則返回 null。
        //這個方法會返回鍵為 3 的鍵值對，因為 3 是大於或等於 2 的最小鍵。
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "A");
        map.put(3, "C");
        map.put(5, "E");
        System.out.println(map.ceilingEntry(2)); // 輸出: 3=C

        //2. K ceilingKey(K key)
        //功能: 返回大於或等於指定鍵的最小鍵，若不存在則返回 null。
        //這個方法會返回 5，因為 5 是大於或等於 4 的最小鍵。
        System.out.println(map.ceilingKey(4)); // 輸出: 5

        //3. void clear()
        //功能: 移除此映射中的所有映射。
        //此方法將移除所有元素，並使映射變為空。
        map.clear();
        System.out.println(map.size()); // 輸出: 0

        //4. Object clone()
        //功能: 返回此 TreeMap 實例的淺拷貝。
        //這會創建一個 TreeMap 的淺拷貝，兩個映射共享相同的元素。
        TreeMap<Integer, String> clonedMap = (TreeMap<Integer, String>) map.clone();

        //5. Comparator<? super K> comparator()
        //功能: 返回此映射中用於排序鍵的比較器，如果此映射使用鍵的自然順序，則返回 null。
        //這裡返回 null，表示鍵是按照自然順序進行排序的。
        TreeMap<Integer, String> naturalMap = new TreeMap<>();
        System.out.println(naturalMap.comparator()); // 輸出: null

        //6. V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
        //功能: 嘗試為指定的鍵和當前映射的值計算一個新的映射，若當前沒有映射，則返回 null。
        //這個方法會將鍵為 1 的值由 "A" 變為 "AB"。
        map.put(1, "A");
        map.compute(1, (k, v) -> v + "B");
        System.out.println(map.get(1)); // 輸出: AB

        //7. V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction)
        //功能: 如果指定的鍵未與任何值相關聯（或者映射為 null），則使用提供的映射函數來計算其值並將其輸入到此映射中，除非計算結果為 null。
        //這會將鍵為 2 的值設定為 "B"，因為原來該鍵沒有對應的值。
        map.computeIfAbsent(2, k -> "B");
        System.out.println(map.get(2)); // 輸出: B

        //8. V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)
        //功能: 如果指定鍵的值存在且非 null，則嘗試基於該鍵及其當前值來計算一個新的映射。
        //這會將鍵為 1 的值由 "A" 變為 "AB"。
        map.put(1, "A");
        map.computeIfPresent(1, (k, v) -> v + "B");
        System.out.println(map.get(1)); // 輸出: AB

        //9. boolean containsKey(Object key)
        //功能: 如果此映射包含指定鍵的映射，則返回 true。
        //這會檢查映射中是否包含鍵為 1 的元素。
        System.out.println(map.containsKey(1)); // 輸出: true

        //10. boolean containsValue(Object value)
        //功能: 如果此映射包含至少一個鍵映射到指定的值，則返回 true。
        //這會檢查映射中是否有某個值為 "C" 的元素。
        System.out.println(map.containsValue("C")); // 輸出: true

        //11. NavigableSet<K> descendingKeySet()
        //功能: 返回此映射中鍵的逆序 NavigableSet 視圖。
        //這會返回包含所有鍵的逆序集合。
        NavigableSet<Integer> descSet = map.descendingKeySet();
        System.out.println(descSet); // 輸出: [5, 3, 1]

        //12. NavigableMap<K, V> descendingMap()
        //功能: 返回此映射中映射的逆序視圖。
        //這會返回映射的逆序視圖。
        NavigableMap<Integer, String> descMap = map.descendingMap();
        System.out.println(descMap); // 輸出: {5=E, 3=C, 1=A}

        //13. Set<Map.Entry<K, V>> entrySet()
        //功能: 返回此映射中映射的 Set 視圖。
        //這會返回一個 Set，其中包含所有的鍵值對。
        Set<Map.Entry<Integer, String>> entrySet = map.entrySet();
        for (Map.Entry<Integer, String> entry : entrySet) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
        // 輸出:
        // 1=A
        // 3=C
        // 5=E

        //14. Map.Entry<K, V> firstEntry()
        //功能: 返回此映射中與最小鍵對應的鍵值映射，若映射為空則返回 null。
        //這會返回最小鍵（1）及其對應的值（"A"）。
        System.out.println(map.firstEntry()); // 輸出: 1=A

        //15. K firstKey()
        //功能: 返回此映射中最小的鍵，若映射為空則返回 null。
        //這會返回映射中最小的鍵（1）。
        System.out.println(map.firstKey()); // 輸出: 1

        //16. Map.Entry<K, V> floorEntry(K key)
        //功能: 返回與最大鍵小於或等於給定鍵的鍵值映射，若不存在則返回 null。
        //這會返回鍵為 3 的鍵值對，因為它是小於或等於 4 的最大鍵。
        System.out.println(map.floorEntry(4)); // 輸出: 3=C

        //17. K floorKey(K key)
        //功能: 返回小於或等於給定鍵的最大鍵，若不存在則返回 null。
        //這會返回鍵為 3 的值，因為它是小於或等於 4 的最大鍵。
        System.out.println(map.floorKey(4)); // 輸出: 3

        //18. V get(Object key)
        //功能: 返回指定鍵對應的值，如果此映射中不存在該鍵的映射，則返回 null。
        //此方法返回鍵為 1 的對應值 "A"，而對於不存在的鍵（如 2），則返回 null。
        map.put(1, "A");
        System.out.println(map.get(1)); // 輸出: A
        System.out.println(map.get(2)); // 輸出: null

        //19. SortedMap<K, V> headMap(K toKey)
        //功能: 返回此映射中鍵小於 toKey 的那部分的視圖。
        //這會返回一個視圖，包含所有鍵小於 4 的元素。
        SortedMap<Integer, String> headMap = map.headMap(4);
        System.out.println(headMap); // 輸出: {1=A, 3=C}

        //20. NavigableMap<K, V> headMap(K toKey, boolean inclusive)
        //功能: 返回此映射中鍵小於（或若 inclusive 為 true，則鍵小於或等於）toKey 的那部分的視圖。
        //這會返回一個視圖，包含所有鍵小於或等於 4 的元素。
        NavigableMap<Integer, String> headMapInclusive = map.headMap(4, true);
        System.out.println(headMapInclusive); // 輸出: {1=A, 3=C, 5=E}

        //21. Map.Entry<K, V> higherEntry(K key)
        //功能: 返回與大於給定鍵的最小鍵對應的鍵值映射，若不存在則返回 null。
        //這會返回鍵為 3 的鍵值對，因為它是大於 2 的最小鍵。
        System.out.println(map.higherEntry(2)); // 輸出: 3=C

        //22. K higherKey(K key)
        //功能: 返回大於給定鍵的最小鍵，若不存在則返回 null。
        //這會返回大於 2 的最小鍵（即 3）。
        System.out.println(map.higherKey(2)); // 輸出: 3

        //23. Set<K> keySet()
        //功能: 返回此映射中鍵的 Set 視圖。
        //這會返回映射中所有鍵的集合。
        Set<Integer> keys = map.keySet();
        System.out.println(keys); // 輸出: [1, 3, 5]

        //24. Map.Entry<K, V> lastEntry()
        //功能: 返回此映射中與最大鍵對應的鍵值映射，若映射為空則返回 null。
        //這會返回最大鍵（5）及其對應的值（"E"）。
        System.out.println(map.lastEntry()); // 輸出: 5=E

        //25. K lastKey()
        //功能: 返回此映射中最大的鍵，若映射為空則返回 null。
        //這會返回映射中最大的鍵（5）。
        System.out.println(map.lastKey()); // 輸出: 5

        //26. Map.Entry<K, V> lowerEntry(K key)
        //功能: 返回與小於給定鍵的最大鍵對應的鍵值映射，若不存在則返回 null。
        //這會返回鍵為 1 的鍵值對，因為它是小於 3 的最大鍵。
        System.out.println(map.lowerEntry(3)); // 輸出: 1=A

        //27. K lowerKey(K key)
        //功能: 返回小於給定鍵的最大鍵，若不存在則返回 null。
        //這會返回小於 3 的最大鍵（即 1）。
        System.out.println(map.lowerKey(3)); // 輸出: 1

        //28. V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction)
        //功能: 如果指定的鍵尚未與任何值相關聯，或者其值為 null，則將該鍵與給定的非 null 值關聯（可選操作）。
        //此方法會合併鍵為 1 的值，將其原來的值 "A" 與新值 "B" 結合，結果為 "AB"。
        map.put(1, "A");
        map.merge(1, "B", (oldVal, newVal) -> oldVal + newVal);
        System.out.println(map.get(1)); // 輸出: AB

        //29. NavigableSet<K> navigableKeySet()
        //功能: 返回此映射的 包含所有鍵的 NavigableSet 視圖。
        NavigableSet<Integer> navigableKeys = map.navigableKeySet();
        System.out.println(navigableKeys); // 輸出: [1, 3, 5]

        //30. Map.Entry<K, V> pollFirstEntry()
        //功能: 移除，並返回 最小鍵對應的鍵值映射，若映射為空則返回 null（可選操作）。
        System.out.println(map.pollFirstEntry()); // 輸出: 1=A
        System.out.println(map); // 輸出: {3=C, 5=E}

        //31. Map.Entry<K, V> pollLastEntry()
        //功能: 移除，並返回 最大鍵對應的鍵值映射，若映射為空則返回 null（可選操作）。
        System.out.println(map.pollLastEntry()); // 輸出: 5=E
        System.out.println(map); // 輸出: {3=C}

        //32. V put(K key, V value)
        map.put(1, "A");
        map.put(3, "C");
        System.out.println(map); // 輸出: {1=A, 3=C}

        //33. void putAll(Map<? extends K, ? extends V> map)
        //功能: 將指定映射中的所有映射複製到此映射中。
        Map<Integer, String> newMap = new TreeMap<>();
        newMap.put(2, "B");
        map.putAll(newMap);
        System.out.println(map); // 輸出: {1=A, 2=B, 3=C}

        //34. V putFirst(K k, V v)
        //功能: 引發 UnsupportedOperationException，此方法不支援。
        // 不可使用
        // map.putFirst(1, "A");

        //35. V putLast(K k, V v)
        //功能: 引發 UnsupportedOperationException，此方法不支援。
        // 不可使用
        // map.putLast(1, "A");

        //36. V remove(Object key)
        //功能: 如果存在，則移除此鍵的映射(鍵值對)，並返回其對應的值。
        //map.remove(1);此方法會移除鍵為 1 的鍵值對，並返回對應的值 "A"。
        System.out.println(map.remove(1));
        System.out.println(map); // 輸出: {3=C}

        //37. int size()
        //功能: 返回映射中元素(鍵值對)的數量。
        System.out.println(map.size()); // 輸出: 2

        //38. NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)
        //功能: 返回此映射中鍵範圍從 fromKey 到 toKey 的那部分視圖，範圍是否包括端點由 fromInclusive 和 toInclusive 決定。
        NavigableMap<Integer, String> subMap01 = map.subMap(1, true, 3, false);
        System.out.println(subMap01); // 輸出: {1=A}

        //39. SortedMap<K, V> subMap(K fromKey, K toKey)
        //功能: 返回此映射中鍵範圍從 fromKey（包含）到 toKey（不包含）的那部分視圖。
        SortedMap<Integer, String> subMap02 = map.subMap(1, 3);
        System.out.println(subMap02); // 輸出: {1=A}

        //40. SortedMap<K, V> tailMap(K fromKey)
        //功能: 返回此映射中鍵大於或等於 fromKey 的那部分視圖(子映射)。
        SortedMap<Integer, String> tailMap = map.tailMap(2);
        System.out.println(tailMap); // 輸出: {3=C}

        //41. NavigableMap<K, V> tailMap(K fromKey, boolean inclusive)
        //功能: 返回此映射中鍵大於或等於（如果 inclusive 為 true）fromKey 的那部分視圖。
        NavigableMap<Integer, String> tailMapInclusive = map.tailMap(2, true);
        System.out.println(tailMapInclusive); // 輸出: {2=B, 3=C}

        //42. Collection<V> values()
        //功能: 返回此映射中所有值的 Collection 視圖。
        Collection<String> values = map.values();
        System.out.println(values); // 輸出: [A, B, C]

        //43. void clear()
        //功能: 清除此映射中的所有鍵值對。
        map.clear();
        System.out.println(map); // 輸出: {}


    }

}
