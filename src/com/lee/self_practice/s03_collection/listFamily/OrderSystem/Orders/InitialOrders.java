package com.lee.self_practice.s03_collection.listFamily.OrderSystem.Orders;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class InitialOrders {

    // 靜態方法：創建 ArrayList 測試資料
    public static ArrayList<Order> createOrderArrayList() {
        ArrayList<Order> orderArrayList = new ArrayList<>();
        orderArrayList.add(new Order(1, "Yoro", "工館大搖"));
        orderArrayList.add(new Order(2, "雞哥", "大搖"));
        orderArrayList.add(new Order(3, "莫可", "手把"));
        orderArrayList.add(new Order(4, "五股石油王", true, 1, "冠軍金色大搖"));
        orderArrayList.add(new Order(5, "八毛", "hori手把"));
        orderArrayList.add(new Order(6, "大天神", "vitric手把"));
        orderArrayList.add(new Order(7, "RB", "雷蛇hitbox"));
        orderArrayList.add(new Order(8, "又綱", true, 3, "凱迪克大搖"));
        orderArrayList.add(new Order(9, "Hope", "brook轉接器"));
        orderArrayList.add(new Order(10, "馬哥", true, 2, "瘋貓大搖"));
        return orderArrayList;
    }

    // 靜態方法：創建 LinkedList 測試資料
    public static LinkedList<Order> createOrderLinkedList() {
        LinkedList<Order> orderLinkedList = new LinkedList<>();
        orderLinkedList.addAll(createOrderArrayList());
        return orderLinkedList;
    }

    // 靜態方法：創建 PriorityQueue 測試資料
    // 注意：使用 PriorityQueue 需要 Order 類實現 Comparable 接口或提供 Comparator
    //PriorityQueue<Order> orderPriorityQueue = new PriorityQueue<>();
    //PriorityQueue<Order> orderPriorityQueue = new PriorityQueue<>(new Comparator<Order>() {
    //    @Override
    //    public int compare(Order o1, Order o2) {
    //        return Integer.compare(o1.priority, o2.priority);
    //    }
    //});
    public static PriorityQueue<Order> createOrderPriorityQueue() {
        // 使用 priority 作為排序依據
        PriorityQueue<Order> orderPriorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(order -> order.priority)
        );
        orderPriorityQueue.addAll(createOrderArrayList());
        return orderPriorityQueue;
    }
}

