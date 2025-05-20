package com.lee.self_practice.s04_cm.Practice0515;

import java.util.*;

public class Backend_Aggregation {
    public static void main(String[] args) {
        OrderItem orderItem01 = new OrderItem(1, 25, 301, 5, 40);
        OrderItem orderItem02 = new OrderItem(2, 17, 1, 33, 100);
        OrderItem orderItem03 = new OrderItem(3, 325, 36, 24, 360);
        OrderItem orderItem04 = new OrderItem(4, 7, 1, 7, 100);
        OrderItem orderItem05 = new OrderItem(5, 982, 102, 128, 9);
        OrderItem orderItem06 = new OrderItem(6, 25, 36, 24, 360);
        List<OrderItem> orderItemList00 = new ArrayList<>();
        orderItemList00.add(orderItem01);
        orderItemList00.add(orderItem02);
        orderItemList00.add(orderItem03);
        orderItemList00.add(orderItem04);
        orderItemList00.add(orderItem05);
        orderItemList00.add(orderItem06);
        System.out.println(orderItemList00);

        Map<Integer, Double> tempMap = calculateTotalSalesPerProduct(orderItemList00);
        System.out.println("直接print版：");
        System.out.println(tempMap);

        System.out.println("一般Map版：");
        for (Map.Entry<Integer, Double> entry: tempMap.entrySet()) {
            System.out.println("商品編號為" + entry.getKey() + "的總銷售額為" + entry.getValue());
        }

        // map.merge(key,value,(v1,v2) -> v1+v2);
        TreeMap<Integer, Double> treeMap = new TreeMap<>();
        for (Map.Entry<Integer, Double> entry: tempMap.entrySet()) {
            int productId = entry.getKey();
            double tempProductTotal = entry.getValue();
            // 這就是 merge 的用法：
            // 如果 productId 不存在，treeMap.put(productId, tempProductTotal)
            // 如果 productId 存在，ansMap.put(productId, treeMap.get(productId) + tempProductTotal)
            treeMap.merge(productId, tempProductTotal, Double::sum);
            //treeMap.merge(productId, tempProductTotal, (ov, nv) -> ov + nv);
        }

        System.out.println("TreeMap版：");
        System.out.println(tempMap);
        for (Map.Entry<Integer, Double> entry: treeMap.entrySet()) {
            System.out.println("商品編號為" + entry.getKey() + "的總銷售額為" + entry.getValue());
        }
    }

    // 計算各商品的總銷售金額
    static Map<Integer, Double> calculateTotalSalesPerProduct(List<OrderItem> orderItemList) {
        Map<Integer, Double> ansMap = new LinkedHashMap<>();
        for (OrderItem orderItem: orderItemList) {
            int productId = orderItem.getProductId();
            double tempProductTotal = orderItem.getQuantity()*orderItem.getPricePerItem();
            if (ansMap.containsKey(productId)) {
                double d = ansMap.get(productId) + tempProductTotal;
                ansMap.put(productId, d);
            } else {
                ansMap.put(orderItem.getProductId(), orderItem.getQuantity()*orderItem.getPricePerItem());
            }
        }
        return ansMap;
    }

}




// 每個 OrderItem 代表了某個訂單中的某樣商品購買數量及單價
// OrderItem，包含 orderItemId (整數)、orderId (整數)、productId (整數，關聯到哪個商品)、
// quantity (整數，購買數量) 和 pricePerItem (雙精度浮點數，商品單價) 屬性。
class OrderItem {
    int orderItemId; // 為「訂單明細 ID」或「訂單項目 ID」
    int orderId; // 訂單ID
    int productId; // 商品種類ID
    int quantity; // 商品數量
    double pricePerItem; // 商品單價

    public OrderItem(int orderItemId, int orderId, int productId, int quantity, double pricePerItem) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

//    public String toString() {
//        return "123";
//    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    public String toString() {
        return "OrderItem【"
                + "orderItemId=" + orderItemId
                + "orderId=" + orderId
                + "productId=" + productId
                + "quantity=" + quantity
                + "pricePerItem=" + pricePerItem
                + "】";
    }
}