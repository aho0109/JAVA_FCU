package com.lee.self_practice.s04_cm.Practice0520;

import java.util.*;

public class Backend_Filter {
    public static void main(String[] args) {
        // 10 筆 Order 物件
        Order0520 order01 = new Order0520(101, 1, 1500.0);   // Customer 1, High Value
        Order0520 order02 = new Order0520(102, 2, 500.0);    // Customer 2, Low Value
        Order0520 order03 = new Order0520(103, 1, 2500.0);   // Customer 1, High Value
        Order0520 order04 = new Order0520(104, 3, 999.99);   // Customer 3, Low Value (just under threshold)
        Order0520 order05 = new Order0520(105, 4, 1200.50);  // Customer 4, High Value
        Order0520 order06 = new Order0520(106, 2, 300.0);    // Customer 2, Low Value
        Order0520 order07 = new Order0520(107, 5, 1800.0);   // Customer 5, High Value
        Order0520 order08 = new Order0520(108, 1, 800.0);    // Customer 1, Low Value
        Order0520 order09 = new Order0520(109, 4, 200.0);    // Customer 4, Low Value
        Order0520 order10 = new Order0520(110, 3, 1000.0);   // Customer 3, High Value (exactly at threshold)

        List<Order0520> orderList = new ArrayList<>();
        orderList.add(order01);
        orderList.add(order02);
        orderList.add(order03);
        orderList.add(order04);
        orderList.add(order05);
        orderList.add(order06);
        orderList.add(order07);
        orderList.add(order08);
        orderList.add(order09);
        orderList.add(order10);

        for (Order0520 order0520: orderList) {
            System.out.println(order0520);
        }

        Set<Integer> set = getHighValueCustomerIds(orderList, 1000);

        System.out.println("set直接版");
        System.out.println(set);

        System.out.println("set.toArray()版");
        for(Object o : set.toArray()) {
            System.out.println(o);
        }

        System.out.println(set.iterator());
        Iterator<Integer> it = set.iterator();
        System.out.println("while + iterator版");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("for-each版");
        for (Integer integer : set) {
            System.out.println(integer);
        }

    }

    // 接收一個 List<Order> 作為輸入，並回傳一個 Set<Integer>，其中包含所有訂單總金額超過預設閾值的客戶 ID。
    static Set<Integer> getHighValueCustomerIds(List<Order0520> orderList, double threshold) {
        TreeSet<Integer> vipTreeSet = new TreeSet<>();
        for (Order0520 order: orderList) {
            if (order.getAmount() >= threshold) {
                vipTreeSet.add(order.getCustomerId());
            }
        }
        return vipTreeSet;
    }
}
