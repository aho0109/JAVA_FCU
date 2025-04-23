package com.lee.self_practice.object_basic.b99_collection;

import java.util.*;

public class TempTest {
    public static void main(String[] args) {
        ArrayList<TempPerson> arrlist = new ArrayList<>();
        arrlist.add(new TempPerson(20, "又綱"));
        arrlist.add(new TempPerson(40, "石油王"));

        LinkedList<TempPerson> limklist = new LinkedList<>();
        // 記憶體中有兩個Node節點物件，
        // 該物件內存放的資訊是 TempPerson 物件的指向資訊 + 前一個節點的指向資訊 + 後一個節點的指向資訊，
        // 而 TempPerson 物件實際上是在記憶體的別處。
        limklist.add(new TempPerson(27, "馬哥"));
        limklist.add(new TempPerson(37, "板桑"));

        // 得到的是TempPerson(40, "石油王") 物件的參考，沒問題
        System.out.println(arrlist.get(1));
        // 我以為得到的是Node物件的參考，
        // 但實際上LinkedList的get會幫忙提取Node物件內部，
        // 把那個 Node.item 裡的物件參考取出來回傳，
        // 所以一樣是TempPerson物件的參考
        System.out.println(limklist.get(1));

        //
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();


        String[] strArr = new String[]{"man", "bear", "pig"};
        Collection<String> collectionA = new ArrayList<>(Arrays.asList(strArr));
        Collection<String> collectionB = new ArrayList<>(List.of("人", "熊", "豬"));
        System.out.println(collectionA.toString());
        System.out.println(collectionB.toString());

    }

}
