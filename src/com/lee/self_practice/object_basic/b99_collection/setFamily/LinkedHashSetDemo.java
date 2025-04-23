package com.lee.self_practice.object_basic.b99_collection.setFamily;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.SequencedSet;

// 它是 Set 的一種實作，元素不可重複
// 繼承HashSet
// 保持插入順序（跟 HashSet 不一樣）
// Java 8 的 LinkedHashSet → 只能當有順序的 Set，沒有頭尾操作功能。
// Java 21 的 LinkedHashSet → 除了順序性，還支援 SequencedSet 新功能，
// 能夠操作開頭與結尾元素，甚至直接反轉視圖。
// 底層用 LinkedHashMap 來實作
public class LinkedHashSetDemo {
    public static void main(String[] args) {
        // LinkedHashSet()	建立空的 LinkedHashSet
        // LinkedHashSet(Collection<? extends E> c)	建立含指定集合元素的新 LinkedHashSet
        // LinkedHashSet(int initialCapacity)	建立指定初始容量的空集合
        // LinkedHashSet(int initialCapacity, float loadFactor)	指定初始容量與負載因子
        LinkedHashSet<Integer> lhset1 = new LinkedHashSet<>();
        LinkedHashSet<Integer> lhset2 = new LinkedHashSet<>(Arrays.asList(1, 2, 3));
        LinkedHashSet<Integer> lhset3 = new LinkedHashSet<>(10);

        // 繼承許多HashSet的方法

        // 以下為Java 21+ 實作 SequencedSet 後，新增可使用的方法
        LinkedHashSet<String> set = new LinkedHashSet<>();
        set.add("A"); // 集合家族的add都等同addFirst
        set.add("B");
        set.add("C");
        System.out.println("初始集合：" + set);

        //✅ addFirst 把元素放最前面
        set.addFirst("X");
        System.out.println("addFirst(\"X\") 之後：" + set);

        //✅ addLast 把元素放最後面
        set.addLast("Z");
        System.out.println("addLast(\"Z\") 之後：" + set);

        //✅ 取得第一個元素
        System.out.println("第一個元素：" + set.getFirst());

        //✅ 取得最後一個元素
        System.out.println("最後一個元素：" + set.getLast());

        //✅ 移除第一個元素
        set.removeFirst();
        System.out.println("移除第一個元素後：" + set);

        //✅ 移除最後一個元素
        set.removeLast();
        System.out.println("移除最後一個元素後：" + set);

        System.out.println("===================================");

        //✅ 取得反轉視圖
        // reversed() 是 「動態視圖」，不是複製，雙方同步。
        // 視圖和原集合的操作互相影響。
        // 視圖的順序永遠是原集合的倒過來，只改「看法」，
        LinkedHashSet<String> revLHSet = new LinkedHashSet<>();
        revLHSet.add("A");
        revLHSet.add("B");
        revLHSet.add("C");
        revLHSet.add("D");
        System.out.println("原始集合：" + revLHSet);

        // 取得反轉視圖
        SequencedSet<String> reversedView = revLHSet.reversed();
        System.out.println("反轉視圖：" + reversedView);

        // 從反轉視圖移除第一個元素 (D)
        reversedView.removeFirst();
        System.out.println("從反轉視圖移除第一個元素後：");
        System.out.println("原始集合：" + revLHSet);
        System.out.println("反轉視圖：" + reversedView);

        // 從原集合新增一個元素
        revLHSet.add("E");
        System.out.println("原集合新增 E 後：");
        System.out.println("原始集合：" + revLHSet);
        System.out.println("反轉視圖：" + reversedView);

        System.out.println("===================================");

        // 沒有指定初始容量（可能多次 rehash），每次 rehash 都要重新分配空間，影響效能。
        // 預設容量 16，放滿 16 → rehash 到 32 → 64 → 128 …
        LinkedHashSet<Integer> set1 = new LinkedHashSet<>();
        for (int i = 0; i < 1000; i++) {
            set1.add(i);
        }

        // static 方法
        // 指定容量，減少 rehash 次數
        // 直接開好足夠空間，幾乎不需要 rehash，效能提升。
        // 會自動依照「你要放 100 個元素」+ 預設負載因子 0.75，
        // 去計算出最適合的初始容量值，通常會大於 100，確保你放 100 個元素時，不會超過負載因子限制。
        LinkedHashSet<Integer> lhsetXX1 = LinkedHashSet.newLinkedHashSet(1000);
        for (int i = 0; i < 1000; i++) {
            lhsetXX1.add(i);
        }

        // 比較建構子，
        // 內部其實是呼叫：super(1000, 0.75f)
        // 也就是 LinkedHashSet 本身是用 LinkedHashMap 實作，而 LinkedHashMap 再交給 HashMap，
        // 這個 100 就是 HashMap 的 bucket 初始容量，超過負載因子（0.75）就 rehash。
        LinkedHashSet<Integer> lhsetXX2 = new LinkedHashSet<>(1000);

    }
}
