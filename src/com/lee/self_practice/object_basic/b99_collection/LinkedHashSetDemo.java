package com.lee.self_practice.object_basic.b99_collection;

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
        set.add("A"); // 等同addFirst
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
        System.out.println("反轉視圖：" + reversedView);    }
}
