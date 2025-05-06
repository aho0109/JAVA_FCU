package com.lee.self_practice.s02_map;

import java.util.*;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

//        clear()
//        用途說明： 將 LinkedHashMap 中的所有鍵值對清除，讓地圖變為空。
//        常見錯誤提醒：
//        clear() 會將所有的元素清除，一旦呼叫後，再進行 get() 或是 keySet() 操作，會返回空集合或 null。
//        使用後請注意，clear() 會改變物件的狀態，必須確保程式邏輯需要清除資料再呼叫。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("D", 4);
        map.put("E", 5);
        map.clear();  // 清空所有資料
        System.out.println(map);  // 輸出：{}

//        boolean containsValue(Object value)
//        用途說明： 檢查 LinkedHashMap 中是否有某個值對應到一個或多個鍵。如果有，返回 true；否則返回 false。
//        常見錯誤提醒：
//        檢查的是 value，而不是 key。
//        containsValue() 不檢查 key，若需要查找某個 key，使用 containsKey()。
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("D", 4);
        map.put("E", 5);
        System.out.println(map.containsValue(2));  // true
        System.out.println(map.containsValue(3));  // false

//        Set<Map.Entry<K,V>> entrySet()
//        用途說明： 返回 LinkedHashMap 中所有鍵值對的 Set 視圖，可以通過它遍歷所有條目。
//        常見錯誤提醒：
//        修改 entrySet() 內部的元素會影響原來的 LinkedHashMap。
//        不可以同時修改集合中的元素，否則會拋出 ConcurrentModificationException。
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue()); // 輸出 A=1, B=2
        }

//        V get(Object key)
//        用途說明： 根據傳入的 key 取得對應的 value。如果 key 不存在，則返回 null。
//        常見錯誤提醒：
//        如果 key 不存在，會返回 null，因此需要處理 null 值的情況。
//        若傳入 null 作為 key，請確保你的 LinkedHashMap 支援 null 作為 key。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        System.out.println(map.get("A"));  // 輸出 1
        System.out.println(map.get("B"));  // 輸出 null

//        Set<K> keySet()
//        用途說明： 返回 LinkedHashMap 中所有鍵的 Set 視圖。
//        常見錯誤提醒：
//        keySet() 返回的是 Set，可以保證 key 不重複。
//        直接操作 keySet() 不會影響原來的 LinkedHashMap，但修改 keySet() 中的元素會影響原來的 Map。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        for (String key : map.keySet()) {
            System.out.println(key);  // 輸出 A 和 B
        }

//        static <K,V> LinkedHashMap<K,V> newLinkedHashMap(int numMappings)
//        用途說明： 根據預期的元素數量創建一個新的空的 LinkedHashMap，以減少擴容的次數。
//        常見錯誤提醒：
//        儘管可以設置容量，LinkedHashMap 還是會在達到容量限制時自動擴容。因此，這個方法的主要目的是減少重新分配內存的次數，但仍需要合理估算。
//        若提供的 numMappings 值過大，可能會造成不必要的內存浪費。
        LinkedHashMap<String, Integer> map = LinkedHashMap.newLinkedHashMap(100);

//        V putFirst(K k, V v)
//        用途說明： 如果 LinkedHashMap 中不存在此鍵值對，則插入；若已存在，則更新值。該方法將元素插入到最前面。
//        常見錯誤提醒：
//        該方法是可選操作，並不一定是所有 LinkedHashMap 實作都支持的。
//        只會把新插入的元素放在最前面，若是更新已存在的元素，它的順序會保持不變。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.putFirst("B", 2);  // 插入到最前面
        System.out.println(map);  // 輸出 {B=2, A=1}

//        V putLast(K k, V v)
//        用途說明： 如果 LinkedHashMap 中不存在此鍵值對，則插入；若已存在，則更新值。該方法將元素插入到最後面。
//        常見錯誤提醒：
//        該方法是可選操作，並不一定是所有 LinkedHashMap 實作都支持的。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.putLast("B", 2);  // 插入到最後面
        System.out.println(map);  // 輸出 {A=1, B=2}

//        protected boolean removeEldestEntry(Map.Entry<K, V> eldest)
//        用途說明： 這是 LinkedHashMap 中的一個保護方法，用於確定是否移除最舊的條目。可用於實現 LRU Cache 的邏輯。
//        常見錯誤提醒：
//        這個方法是 protected 的，必須在子類中覆寫才能使用。
//        確保正確的邏輯處理最舊元素的移除，否則可能導致不必要的資料丟失。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(5, 0.75F, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
                return size() > 3;  // 當 Map 超過 3 個條目時，移除最舊的條目
            }
        };
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("D", 4);  // 此時 A 被移除
        System.out.println(map);  // 輸出 {B=2, C=3, D=4}

//        SequencedMap<K,V> reversed()
//        用途說明： 返回 LinkedHashMap 的反向順序視圖。
//        常見錯誤提醒：
//        reversed() 返回的是一個新的視圖，原 LinkedHashMap 本身不會改變。
//        reversed() 方法只提供反向的視圖，而不會改變原來的 Map 資料順序。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        SequencedMap<String, Integer> reversed = map.reversed();
        System.out.println(reversed);  // 輸出 {B=2, A=1}

//        SequencedSet<Map.Entry<K,V>> sequencedEntrySet()
//        用途說明： 返回按順序排列的 entrySet() 視圖，保持插入或訪問順序。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        SequencedSet<Map.Entry<String, Integer>> entries = map.sequencedEntrySet();
        System.out.println(entries);  // 輸出所有條目，按順序排列

//        SequencedSet<K> sequencedKeySet()
//        用途說明： 返回按順序排列的 keySet() 視圖。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        SequencedSet<String> keys = map.sequencedKeySet();
        System.out.println(keys);  // 輸出所有鍵，按順序排列

//        SequencedCollection<V> sequencedValues()
//        用途說明： 返回按順序排列的 values() 視圖。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        SequencedCollection<Integer> values = map.sequencedValues();
        System.out.println(values);  // 輸出所有值，按順序排列

//        Collection<V> values()
//        用途說明： 返回 LinkedHashMap 中所有值的集合。
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        Collection<Integer> values = map.values();
        System.out.println(values);  // 輸出 [1, 2]

    }


}
