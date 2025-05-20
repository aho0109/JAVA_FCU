package com.lee.self_practice.s04_cm.Practice0520_2;

import java.util.*;
import java.util.stream.Collectors;

public class Backend_DataConsolidation {
    public static void main(String[] args) {
        // 產品數據
        List<Product> allProducts = new ArrayList<>();
        allProducts.add(new Product(101, "Java Programming Book", "Books"));
        allProducts.add(new Product(102, "Mechanical Keyboard", "Electronics"));
        allProducts.add(new Product(103, "Ergonomic Mouse", "Electronics"));
        allProducts.add(new Product(104, "Water Bottle 1L", "Home & Kitchen"));
        allProducts.add(new Product(105, "Coffee Mug Set", "Home & Kitchen"));
        allProducts.add(new Product(106, "Python Learning Course", "Books"));
        allProducts.add(new Product(107, "LED Desk Lamp", "Electronics"));

        // 客戶數據
        List<Customer> allCustomers = new ArrayList<>();
        allCustomers.add(new Customer(1, "Alice Smith"));
        allCustomers.add(new Customer(2, "Bob Johnson"));
        allCustomers.add(new Customer(3, "Charlie Brown"));
        allCustomers.add(new Customer(4, "Diana Prince"));
        allCustomers.add(new Customer(5, "Eve Adams"));

        // 訂單明細數據 (productId, quantity, pricePerItem)
        List<OrderItem> allOrderItems = new ArrayList<>();
        allOrderItems.add(new OrderItem(1, 1001, 101, 2, 50.0)); // Book: 100.0
        allOrderItems.add(new OrderItem(2, 1001, 102, 1, 120.0)); // Keyboard: 120.0
        allOrderItems.add(new OrderItem(3, 1002, 101, 1, 50.0));  // Book: 50.0
        allOrderItems.add(new OrderItem(4, 1003, 103, 3, 30.0));  // Mouse: 90.0
        allOrderItems.add(new OrderItem(5, 1003, 104, 2, 15.0));  // Bottle: 30.0
        allOrderItems.add(new OrderItem(6, 1004, 102, 2, 120.0)); // Keyboard: 240.0
        allOrderItems.add(new OrderItem(7, 1005, 105, 1, 25.0));  // Mug: 25.0
        allOrderItems.add(new OrderItem(8, 1006, 101, 5, 50.0));  // Book: 250.0
        allOrderItems.add(new OrderItem(9, 1006, 107, 1, 40.0));  // Lamp: 40.0
        allOrderItems.add(new OrderItem(10, 1007, 103, 1, 30.0)); // Mouse: 30.0
        allOrderItems.add(new OrderItem(11, 1008, 106, 1, 80.0)); // Python Course: 80.0

        // 訂單數據 (用於 Task 5.3) - 假設這是之前篩選出的高價值訂單
        List<Order> allOrders = new ArrayList<>();
        allOrders.add(new Order(1001, 1, 170.0)); // Alice, total 170
        allOrders.add(new Order(1002, 1, 50.0));  // Alice, total 50
        allOrders.add(new Order(1003, 3, 120.0)); // Charlie, total 120
        allOrders.add(new Order(1004, 2, 240.0)); // Bob, total 240
        allOrders.add(new Order(1005, 5, 25.0));  // Eve, total 25
        allOrders.add(new Order(1006, 4, 290.0)); // Diana, total 290 (Book + Lamp)
        allOrders.add(new Order(1007, 3, 30.0));  // Charlie, total 30
        allOrders.add(new Order(1008, 1, 80.0));  // Alice, total 80

        // 產品折扣數據 (假設來自另一個來源，用於 Task 5.4)
        Map<Integer, Double> productDiscounts = new HashMap<>();
        productDiscounts.put(101, 5.0);  // Book discounted by 5.0
        productDiscounts.put(102, 10.0); // Keyboard discounted by 10.0
        productDiscounts.put(108, 20.0); // A product not in current sales, but exists in discounts
        productDiscounts.put(103, 2.0);  // Mouse discounted by 2.0


        System.out.println("--- Task 5.1: 產品依類別分組 ---");
        Map<String, List<Product>> map51 = categorizeProducts(allProducts);
        System.out.println(map51);

        System.out.println("\n--- Task 5.2: 找出銷量最高的 Top 2 商品 (依總數量) ---");
        Map<String, Double> map52 = getTopNSellingProducts(allOrderItems, allProducts, 5);
        System.out.println(map52);


        System.out.println("\n--- Task 5.3: 將高價值客戶 ID 映射到其名稱 ---"); // 訂單金額 >= 100 的客戶
        System.out.println("\n--- Task 5.4: 合併商品銷售總額與折扣 ---");
    }

    // Task 5.1: 根據產品類別分組產品 categorizeProducts
    // key category value product(ArrayList)
    static Map<String, List<Product>> categorizeProducts(List<Product> allProducts) {
        HashMap<String, List<Product>> hashMap = new HashMap<>();
        for (Product prod: allProducts) {
            String s = prod.getCategory();
            if (hashMap.containsKey(s)) {
                hashMap.get(s).add(prod);
            } else {
                ArrayList<Product> newarrayList = new ArrayList<>();
                newarrayList.add(prod);
                hashMap.put(prod.getCategory(), newarrayList);
            }
        }
        return hashMap;
    }

    // Task 5.2: 找出銷量最高的 Top N 商品 (依總數量) getTopNSellingProducts
    //   1. 計算每個商品的總銷售數量。
    //   2. 根據總銷售數量找到前 n 名的商品。
    //   3. 回傳包含這 Top n 商品及其總數量的 Map。
    static Map<String, Double> getTopNSellingProducts(List<OrderItem> allOrderItems, List<Product> allProducts, int n) {
        // 用來回傳的<商品名，總銷售額>
        HashMap<String, Double> hashMap = new HashMap<>();
        // 用來改存allProducts的，方便透過productId快速找到productName(因目前假資料productId和index不匹配)
        HashMap<Integer, String> hashMapForAllProducts = new HashMap<>();
        for (Product product: allProducts) {
            hashMapForAllProducts.put(product.getProductId(), product.getProductName());
        }

        // productID 銷售總額
        for (OrderItem oi: allOrderItems) {
            int pId = oi.getProductId();
            String productName = hashMapForAllProducts.get(pId);
            // 無此商品名警告
            if (productName == null) {
                System.err.println("警告: OrderItem 中商品 ID " + pId + " 未在產品列表中找到。跳過此項目。");
                continue;
            }
            if (hashMap.containsKey(productName)) {
                double origSelling = hashMap.get(productName);
                double newSelling = oi.getQuantity()*oi.getPricePerItem();
                hashMap.put(productName, origSelling + newSelling);
            } else {
                hashMap.put(productName, oi.getQuantity()*oi.getPricePerItem());
            }
        }

        // 接著，處理優先排序
        // 使用 Lambda 表達式
        // sortedEntries.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));
        // 匿名內部類寫法
        List<Map.Entry<String, Double>> sortedlist = new LinkedList<>(hashMap.entrySet());
        sortedlist.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Map.Entry<String, Double> entry1, Map.Entry<String, Double> entry2) {
                // 降序排序：用 entry2 的值比較 entry1 的值
                // 如果是升序，則是 entry1.getValue().compareTo(entry2.getValue());
                return entry2.getValue().compareTo(entry1.getValue());
            }
        });

        // 擷取前 N 名的結果並放入新的 Map
        Map<String, Double> topNMap = new LinkedHashMap<>();
        // *******確保不會超出列表大小*******
        int limit = Math.min(n, sortedlist.size());
        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Double> entry = sortedlist.get(i);
            topNMap.put(entry.getKey(), entry.getValue());
        }

        return topNMap;
    }

    public static Map<String, Double> getTopNSellingProductsStream(List<OrderItem> allOrderItems, List<Product> allProducts, int n) {

        // 輔助 Map: 預先建立 productId 到 productName 的映射，方便快速查詢
        Map<Integer, String> productIdToNameMap = allProducts.stream()
                .collect(Collectors.toMap(Product::getProductId, Product::getProductName));

        // 1. 計算每個商品名稱的總銷售金額
        Map<String, Double> totalSalesMap = allOrderItems.stream()
                .map(item -> {
                    String productName = productIdToNameMap.get(item.getProductId());
                    if (productName == null) {
                        System.err.println("警告: OrderItem 中商品 ID " + item.getProductId() + " 未在產品列表中找到。跳過此項目。");
                        return null; // 返回 null 或拋出異常，然後在下一步過濾掉
                    }
                    // 返回一個包含商品名稱和該明細銷售金額的 Map.Entry
                    return new AbstractMap.SimpleEntry<>(productName, item.getQuantity() * item.getPricePerItem());
                })
                .filter(Objects::nonNull) // 過濾掉為 null 的項目 (即找不到商品名稱的警告項)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey, // 以 Map.Entry 的 key (商品名稱) 作為分組鍵
                        Collectors.summingDouble(Map.Entry::getValue) // 對分組內的 Map.Entry 的 value (明細銷售金額) 求和
                ));

        // 2. 對結果進行排序並擷取前 N 名
        return totalSalesMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()) // 依值（金額）降序排序
                .limit(n) // 擷取前 N 個
                .collect(Collectors.toMap(
                        Map.Entry::getKey,       // 最終 Map 的 key 是 entry 的 key (商品名稱)
                        Map.Entry::getValue,      // 最終 Map 的 value 是 entry 的 value (總銷售金額)
                        (oldValue, newValue) -> oldValue, // 合併函數：如果 key 衝突，保留舊值 (這裡因為 limit 後 key 唯一，所以實際不會用到)
                        LinkedHashMap::new        // 確保結果 Map 保持排序後的順序
                ));
    }


    // Task 5.3: 將高價值客戶 ID 映射到其名稱 mapHighValueCustomerIdsToNames


    // Task 5.4: 合併商品銷售總額與折扣 combineSalesAndDiscounts
    // 輸入: Map<Integer, Double> totalSalesMap (商品銷售總額), Map<Integer, Double> productDiscountsMap (商品折扣)
    // 輸出: Map<Integer, Double> (修改後的 totalSalesMap，折扣會從銷售總額中扣除)
    // 邏輯: 遍歷 productDiscountsMap，將折扣值從 totalSalesMap 中對應的商品銷售額中扣除。
    //       如果 totalSalesMap 中沒有該商品，則將折扣值作為該商品的負銷售額（表示僅有折扣）。
    // 限制: 鼓勵使用 Map.merge()，也可以用傳統 if/else 邏輯。
}
