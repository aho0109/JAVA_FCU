package com.lee.self_practice.s04_cm.Practice0514;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
// 建立一個 List<Order>，包含所有 Order 物件。請確保有不同的客戶 ID，並且至少有一個客戶有多個訂單。

// 對於迴圈中的每一個 Order 物件：
// 獲取該訂單的 customerId。
// 檢查結果 Map 中是否已經存在這個 customerId 作為鍵。
// 如果存在： 獲取該 customerId 對應的 List<Order>，然後將當前的 Order 物件添加到這個 List 中。
// 如果不存在： 創建一個新的 ArrayList<Order>，將當前的 Order 物件添加到這個新的 List 中，然後將這個 customerId 和這個新的 List 作為一對鍵值放入結果 Map 中。
public class Backend0514_02 {
    // 在 main 方法中呼叫這個方法，並印出回傳的 Map 的內容，驗證訂單是否按照客戶 ID 正確分組。
    public static void main(String[] args) {
        Customer customer01 = new Customer(1, "五股石油王");
        Customer customer02 = new Customer(2, "小向");
        Customer customer03 = new Customer(3, "板桑");
        Customer customer04 = new Customer(4, "小結巴");
        Customer customer05 = new Customer(5, "根本直樹");
        Order order01 = new Order(1, 2, 599);
        Order order02 = new Order(2, 5, 100);
        Order order03 = new Order(3, 1, 6000.15);
        Order order04 = new Order(4, 4, 15);
        Order order05 = new Order(5, 2, 49.6);
        Order order06 = new Order(6, 4, 1008);
        Order order07 = new Order(7, 1, 20);
        Order order08 = new Order(8, 3, 1999);
        Order order09 = new Order(9, 2, 124506);
        Order order10 = new Order(10, 3, 89.99);
        List<Order> list = List.of(order01, order02, order03, order04, order05, order06, order07, order08, order09, order10);

        Map<Integer, List<Order>> map = groupOrdersByCustomer(list);
        for (Map.Entry<Integer, List<Order>> ent: map.entrySet()) {
            System.out.println("customerID為" + ent.getKey() + "的客人，總共有以下訂單：");
            List<Order> tempList = ent.getValue();
            for (Order o: tempList) {
                System.out.println("\t\t訂單編號：" + o.getOrderId() + "\t訂單金額：" + o.getAmount());
            }
        }
    }

    static Map<Integer, List<Order>> groupOrdersByCustomer(List<Order> list) {
        HashMap<Integer, List<Order>> map = new HashMap<>();
        for (Order o: list) {
            int customerId = o.getCustomerId();
            if (map.containsKey(customerId)) {
                map.get(customerId).add(o);
            }else {
                map.put(customerId, new ArrayList<>());
                // 常忘記！！！！記得將這一次的Order加進去
                map.get(customerId).add(o);
            }
        }
        return map;
    }

    static Map<Integer, List<Order>> groupOrdersByCustomerANS(List<Order> list) {
        HashMap<Integer, List<Order>> map = new HashMap<>();
        for (Order o : list) {
            int customerId = o.getCustomerId();
            List<Order> customerOrders; // 宣告一個變數來存放或取得該客戶的訂單列表
            if (map.containsKey(customerId)) {
                // 如果 Map 中已經有這個客戶的 List，就取得它
                customerOrders = map.get(customerId);
            } else {
                // 如果是第一次遇到這個客戶，創建一個新的列表，
                customerOrders = new ArrayList<>(); // <-- 先創建新的列表
                // 並將這個新的列表放入 Map 中 (Map 現在知道這個客戶對應哪個列表了)
                map.put(customerId, customerOrders); // <-- 將新列表放入 Map
            }
            // 無論是取得舊的列表還是創建新的列表，都將當前訂單加入這個列表 (使用 customerOrders 變數)
            customerOrders.add(o);
        }
        return map;
    }
}

class Customer {
    private final int customerId; // 整數，唯一識別碼
    private String customerName; // 這個類別在這個題目中主要用於概念說明，實際分組將直接使用訂單中的 customerId。

    Customer(int customerId, String s) {
        this.customerId = customerId;
        this.customerName = s;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }
}

class Order {
    private final int orderId; // 整數，唯一識別碼
    private int customerId; // 整數，關聯到哪個客戶
    private double amount; // 訂單金額

    Order(int oid, int cid, double d) {
        this.orderId = oid;
        this.customerId = cid;
        this.amount = d;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }
}