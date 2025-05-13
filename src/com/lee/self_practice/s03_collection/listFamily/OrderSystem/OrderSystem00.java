package com.lee.self_practice.s03_collection.listFamily.OrderSystem;

// 線上商店的後台訂單處理系統，系統需要處理以下幾個資料結構與邏輯：
// ArrayList — 用來儲存所有當天所有客戶下的訂單紀錄（按下單順序排列，可查詢、統計）
// LinkedList — 用來實作客服的訂單撤回隊列（允許隨時撤銷最近幾筆訂單，類似 Stack / Queue 結構）
// PriorityQueue — 用來管理VIP 客戶的緊急訂單處理佇列（根據訂單優先權處理，數字越小優先權越高）

// 📌 功能需求：
// 新增訂單（一般或 VIP）
// 查詢當日所有訂單
// 撤回最近一筆訂單
// 顯示目前 VIP 緊急處理訂單（依優先權高的先處理）

import com.lee.self_practice.s03_collection.listFamily.OrderSystem.Orders.InitialOrders;
import com.lee.self_practice.s03_collection.listFamily.OrderSystem.Orders.Order;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;

// 📑 功能範例：
// 客戶 A 下單 → 加到 ArrayList
// 客戶 B 下單 → 加到 ArrayList
// VIP C 下單（priority 1）→ 加到 ArrayList + PriorityQueue
// VIP D 下單（priority 3）→ 加到 ArrayList + PriorityQueue
// 撤銷最近一筆 → 從 LinkedList 取出最近訂單，並從 ArrayList 和 PriorityQueue 移除
// 處理下一筆 VIP 緊急訂單 → 從 PriorityQueue 取出
public class OrderSystem00 {
    private ArrayList<Order> arrOrders = InitialOrders.createOrderArrayList();
    private LinkedList<Order> linkOrders = InitialOrders.createOrderLinkedList();
    private PriorityQueue<Order> priOrders = InitialOrders.createOrderPriorityQueue();
    private int orderNum = arrOrders.size();

    public static void main(String[] args) {
        OrderSystem00 os = new OrderSystem00();
        // 所有訂單
        os.showOrders();
        // 新增訂單
        os.createOrder("打火雞", "新電腦");
        os.createOrder("小孩", true, 2, "EWC門票");
        os.createOrder("MenaRD", true, 3, "EWC門票");

        // 所有訂單
        os.showOrders();

        os.deleteOrderVIP();




    }

    // 所有訂單
    public void showOrders() {
        System.out.println(arrOrders);
        System.out.println(linkOrders);
        System.out.println(priOrders);
    }

    // 新增訂單(VIP)
    public void createOrder(String name, boolean isVIP, int priority, String detail) {
        arrOrders.add(new Order((orderNum+1), name, isVIP, priority, detail));
        linkOrders.add(new Order((orderNum+1), name, isVIP, priority, detail));
        priOrders.add(new Order((orderNum+1), name, isVIP, priority, detail));
        orderNum++;
    }
    // 新增訂單(一般)
    public void createOrder(String name, String detail) {
        arrOrders.add(new Order((orderNum+1), name, detail));
        linkOrders.add(new Order((orderNum+1), name, detail));
        priOrders.add(new Order((orderNum+1), name, detail));
        orderNum++;
    }
    // 優先處理VIP訂單
    public void deleteOrderVIP() {
        if (priOrders.isEmpty()) {
            System.out.println("目前無訂單");
        }
        Order vipOrder = priOrders.poll();
        arrOrders.remove(vipOrder);
        linkOrders.remove(vipOrder);
    }



}

class OrderService {

}



// 訂單結構


