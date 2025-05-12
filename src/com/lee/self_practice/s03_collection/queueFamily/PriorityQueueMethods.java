package com.lee.self_practice.s03_collection.queueFamily;
import java.util.*;
import java.util.function.Consumer;

public class PriorityQueueMethods {
    // 定義一個類別，實作 Consumer<Integer> 介面，spliterator()用到
    static class PrintIntegerConsumer implements Consumer<Integer> {
        @Override
        public void accept(Integer t) {
            System.out.println(t); // 印出元素
        }
    }

    public static void main(String[] args) {
        AbstractQueue<Integer> abstractQueue = new PriorityQueue<>();

        // 1. add(E e)
        //功能描述：將指定的元素插入此優先佇列。
        //繼承/實作：來自 Collection 介面，覆寫自 AbstractQueue 類別。
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10); // 插入元素 10
        //注意事項：
        //如果元素為 null，會拋出 NullPointerException。
        //如果元素無法與佇列中其他元素比較，會拋出 ClassCastException。

        // 2. offer(E e)
        //功能描述：將指定的元素插入此優先佇列。
        //繼承/實作：來自 Queue 介面。
        pq.offer(20); // 插入元素 20
        //注意事項：
        //與 add 方法類似，但在容量受限的佇列中，offer 方法會在插入失敗時返回 false，而不是拋出異常。

        //3. peek()
        //功能描述：檢視此佇列的頭部元素，但不移除。如果佇列為空，返回 null。
        //繼承/實作：來自 Queue 介面。
        pq.add(30);
        Integer head03 = pq.peek(); // head 為 30

        //4. remove(Object o)
        //功能描述：移除佇列中指定的元素（如果存在）。
        //繼承/實作：來自 Collection 介面。
        pq.add(40);
        pq.remove(40); // 移除元素 40
        //注意事項：
        //如果佇列中存在多個相同的元素，僅移除第一個匹配的元素。

        //5. contains(Object o)
        //功能描述：判斷佇列中是否包含指定的元素。
        //繼承/實作：來自 Collection 介面。
        pq.add(50);
        boolean exists = pq.contains(50); // exists 為 true

        //6. toArray()
        //功能描述：返回包含此佇列所有元素的陣列。
        //繼承/實作：來自 Collection 介面。
        pq.add(60);
        Object[] array06 = pq.toArray(); // array[0] 為 60

        //7. public <T> T[] toArray(T[] a)
        //功能描述：返回包含此佇列所有元素的指定類型陣列。
        //繼承/實作：來自 Collection 介面。
        pq.add(70);
        Integer[] array07 = pq.toArray(new Integer[0]); // array[0] 為 70

        //8. iterator()
        //功能描述：返回此佇列元素的迭代器。迭代器返回的元素順序不一定與佇列的優先順序一致。
        //繼承/實作：來自 Collection 介面。
        pq.add(80);
        Iterator<Integer> it = pq.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        //9. size()
        //功能描述：返回此佇列中的元素數量。
        //繼承/實作：來自 Collection 介面。
        //此方法的時間複雜度為 O(1)。
        pq.add(90);
        int size = pq.size(); // size 為 1

        //10. clear()
        //功能描述：移除此佇列中的所有元素。        此方法不會改變佇列的容量。
        //來自 Collection 介面。
        pq.add(100);
        pq.clear(); // 佇列現在為空

        //11. poll()
        //功能描述：檢索並移除此佇列的頭部元素。如果佇列為空，返回 null。
        //來自 Queue 介面。
        pq.add(110);
        Integer head11 = pq.poll(); // head 為 110

        //12. comparator()
        //功能描述：返回用於此佇列的比較器，如果使用自然排序，則返回 null。
        //來自 Queue 介面。
        Comparator<? super Integer> comp = pq.comparator(); // comp 為 null

        //13. spliterator()
        //功能描述：返回此佇列元素的 Spliterator（延遲綁定 (late-binding) 、快速失敗 (fail-fast))。
        //來自 Collection 介面。
        pq.add(10);
        pq.add(20);
        pq.add(30);
        Spliterator<Integer> spliterator = pq.spliterator();
        // 建立 Consumer 實例
        PrintIntegerConsumer printConsumer = new PrintIntegerConsumer();
        // 使用 spliterator 遍歷元素
        while (spliterator.tryAdvance(printConsumer)) {
            // 這邊不用寫內容，因為處理邏輯已經寫在 PrintIntegerConsumer 裡面了
        }
        while (spliterator.tryAdvance(new Consumer<Integer>() {
            public void accept(Integer t) {
                System.out.println(t); // 印出每個元素
            }
        }));
        while (spliterator.tryAdvance(t -> {
            System.out.println(t); // 印出每個元素
        }));
        //注意事項：
        //但在 PriorityQueue 中，元素的處理順序不保證。
        //能報告精確的大小，且保證元素非空。
        //提供了一種遍歷集合元素的方式，並且可以被分割成多個部分，以便在不同的執行緒上並行處理。
        //主要用於支援並行處理和串流 (Streams)，例如將 PriorityQueue 轉換為 Stream (stream()) 或並行 Stream (parallelStream()) 時。
        //延遲綁定 (Late-binding)： 這表示 Spliterator 在被創建時，並不會立即與集合的數據源完全綁定。實際的綁定操作和元素的獲取發生在你開始遍歷或分割它時。這在某些情況下可以提高效率。
        //快速失敗 (Fail-fast)： 這是 Spliterator 的一個重要行為特性。如果在一個執行緒使用 Spliterator 遍歷 PriorityQueue 時，另一個執行緒（或同一個執行緒在遍歷之外）結構性地修改了 PriorityQueue（例如，添加或刪除元素，而不是通過 Spliterator 自己的 remove() 方法，如果支持的話），Spliterator 會快速地拋出 ConcurrentModificationException 異常。這有助於檢測並處理並發修改的問題。

        //14. removeIf(Predicate<? super E> filter)
        //功能描述：移除符合指定條件的所有元素。
        //繼承/實作：來自 Collection 介面。
        pq.add(10);
        pq.add(20);
        pq.add(30);
        Iterator<Integer> iterator = pq.iterator();
        while (iterator.hasNext()) {
            Integer element = iterator.next();
            if (element > 15) {
                iterator.remove(); // 移除大於 15 的元素
            }
        }
        System.out.println(pq); // 輸出 [10]
        //注意事項：
        //此方法在 Java 8 中引入。
        //當條件符合時，會直接修改佇列
        //如果 Predicate 條件為 false，該元素會被保留

        //15. removeAll(Collection<?> c)
        //功能描述：從這個 PriorityQueue 中，移除所有存在於指定集合 c 裡的元素。
        //來自 Collection 介面。
        PriorityQueue<Integer> pq15 = new PriorityQueue<>();
        pq.add(150);
        pq.add(160);
        pq.add(170);
        List<Integer> list = Arrays.asList(160, 180); // 準備要移除的集合
        pq.removeAll(list); // 移除 160，180 不存在所以忽略
        System.out.println(pq); // 輸出：[150, 170]
        //用途原理說明：
        //使用 equals() 方法判斷集合中元素與佇列中元素是否相等，若相等就移除。
        //常見錯誤提醒：
        //c 不能是 null，否則會丟 NullPointerException。
        //c 裡面元素型態如果與佇列元素不相容，可能發生 ClassCastException。

        //16. retainAll(Collection<?> c)
        //功能描述：只保留佇列中存在於指定集合 c 裡的元素，其他全部移除。
        //來自 Collection 介面。
        PriorityQueue<Integer> pq16 = new PriorityQueue<>();
        pq.add(180);
        pq.add(190);
        pq.add(200);
        List<Integer> list16 = Arrays.asList(190, 210);
        pq.retainAll(list); // 只保留 190
        //System.out.println(pq); // 輸出：[190]
        //用途原理說明：
        //判斷每個元素是否在 c 裡，不在的元素就移除。
        //常見錯誤提醒：
        //c 不能為 null。
        //相容性相同問題，同樣要小心 ClassCastException。

        //17. forEach(Consumer<? super E> action)
        //功能描述：
        //對佇列中的每個元素，執行指定的 Consumer 動作。
        //繼承/實作：
        //來自 Iterable 介面。
        PriorityQueue<Integer> pq17 = new PriorityQueue<>();
        pq.add(240);
        pq.add(250);
        for (Integer element : pq) {
            System.out.println(element); // 印出每個元素
        }
        //用途原理說明：
        //內部用迭代器依序執行 action.accept(e)。
        //常見錯誤提醒：
        //action 不能為 null，否則丟 NullPointerException。
        //元素順序不保證是優先順序。

        //18. containsAll(Collection<?> c)
        //功能描述：判斷佇列中是否包含 c 中的所有元素。
        //來自 Collection 介面。
        PriorityQueue<Integer> pq18 = new PriorityQueue<>();
        pq.add(220);
        pq.add(230);
        List<Integer> list18 = Arrays.asList(220, 230);
        System.out.println(pq.containsAll(list)); // true
        //用途原理說明：
        //逐一比對 c 中每個元素是否存在於佇列中，靠 equals() 判斷。
        //常見錯誤提醒：
        //c 為 null 會丟 NullPointerException。
        //執行效率為 O(n*m)。
    }

}
