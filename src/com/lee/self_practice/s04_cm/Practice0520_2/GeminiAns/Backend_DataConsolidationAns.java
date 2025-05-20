package com.lee.self_practice.s04_cm.Practice0520_2.GeminiAns;


import java.util.*;

// 確保你的類別 Order, OrderItem, Product, Customer 已經定義並包含 getter 方法
// 如果沒有，請在檔案末尾或獨立檔案中定義它們。

public class Backend_DataConsolidationAns {
    public static void main(String[] args) {
        // --- 範例數據 ---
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


        // --- 呼叫各個任務方法並印出結果 ---

        System.out.println("--- Task 5.1: 產品依類別分組 ---");
        Map<String, List<Product>> categorizedProducts = categorizeProducts(allProducts);
        categorizedProducts.forEach((category, products) -> {
            System.out.println("類別: " + category);
            products.forEach(p -> System.out.println("  - " + p.getProductName()));
        });

        System.out.println("\n--- Task 5.2: 找出銷量最高的 Top 2 商品 (依總數量) ---");
        Map<Integer, Integer> topSellingProducts = getTopNSellingProducts(allOrderItems, 2);
        topSellingProducts.forEach((productId, totalQuantity) ->
                System.out.println("商品 ID: " + productId + ", 總數量: " + totalQuantity));

        System.out.println("\n--- Task 5.3: 將高價值客戶 ID 映射到其名稱 ---");
        // 假設這是來自題目四的結果，訂單金額 >= 100 的客戶
        Set<Integer> highValueCustomerIds = new HashSet<>();
        highValueCustomerIds.add(1); // Alice (170 + 50 + 80 = 300)
        highValueCustomerIds.add(2); // Bob (240)
        highValueCustomerIds.add(3); // Charlie (120 + 30 = 150)
        highValueCustomerIds.add(4); // Diana (290)
        // highValueCustomerIds.add(5); // Eve (25) - 不符合高價值，所以不會加入

        Map<Integer, String> highValueCustomerNames = mapHighValueCustomerIdsToNames(highValueCustomerIds, allCustomers);
        highValueCustomerNames.forEach((id, name) ->
                System.out.println("客戶 ID: " + id + ", 姓名: " + name));

        System.out.println("\n--- Task 5.4: 合併商品銷售總額與折扣 ---");
        // 先計算總銷售額 (這部分你會需要重用或修改題目三的邏輯)
        Map<Integer, Double> totalSalesPerProduct = new HashMap<>();
        // 簡化起見，這裡直接填寫預期的結果，你可以實作一個方法來得到它
        totalSalesPerProduct.put(101, 400.0); // 2*50 + 1*50 + 5*50 = 100 + 50 + 250 = 400
        totalSalesPerProduct.put(102, 360.0); // 1*120 + 2*120 = 120 + 240 = 360
        totalSalesPerProduct.put(103, 120.0); // 3*30 + 1*30 = 90 + 30 = 120
        totalSalesPerProduct.put(104, 30.0);  // 2*15 = 30
        totalSalesPerProduct.put(105, 25.0);  // 1*25 = 25
        totalSalesPerProduct.put(107, 40.0);  // 1*40 = 40
        totalSalesPerProduct.put(106, 80.0);  // 1*80 = 80


        System.out.println("原始銷售總額: " + totalSalesPerProduct);
        System.out.println("產品折扣: " + productDiscounts);

        combineSalesAndDiscounts(totalSalesPerProduct, productDiscounts); // totalSalesPerProduct 將會被修改
        System.out.println("合併後銷售總額 (已扣除折扣): " + totalSalesPerProduct);
    }

    // --- 你需要實作以下四個靜態方法 ---

    // Task 5.1: 根據產品類別分組產品
    // 輸入: List<Product>
    // 輸出: Map<String, List<Product>> (Key: 類別名稱, Value: 該類別下的產品列表)
    // 限制: 使用傳統迴圈
    public static Map<String, List<Product>> categorizeProducts(List<Product> products) {
        Map<String, List<Product>> categorizedMap = new HashMap<>();
        // 你的程式碼
        for (Product product : products) {
            String category = product.getCategory();
            categorizedMap.computeIfAbsent(category, k -> new ArrayList<>()).add(product);
        }
        return categorizedMap;
    }

    // Task 5.2: 找出銷量最高的 Top N 商品 (依總數量)
    // 輸入: List<OrderItem>, int n (表示 Top 幾名)
    // 輸出: Map<Integer, Integer> (Key: 商品 ID, Value: 該商品的總銷售數量)
    // 邏輯:
    //   1. 計算每個商品的總銷售數量。
    //   2. 根據總銷售數量找到前 n 名的商品。
    //   3. 回傳包含這 Top n 商品及其總數量的 Map。
    // 限制: 使用傳統迴圈 (可以輔助 Collections.sort 或 List.sort 來排序)
    public static Map<Integer, Integer> getTopNSellingProducts(List<OrderItem> orderItems, int n) {
        // 1. 計算每個商品的總銷售數量
        Map<Integer, Integer> productQuantities = new HashMap<>();
        for (OrderItem item : orderItems) {
            productQuantities.merge(item.getProductId(), item.getQuantity(), (oldVal, newVal) -> oldVal + newVal);
        }

        // 2. 將 Map 轉換為 List<Map.Entry> 以便排序
        List<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(productQuantities.entrySet());


        // 3. 根據總數量降序排序
        // 這裡可以使用 Lambda，因為排序是 Java 8 引入的標準寫法，如果需要嚴格避免，可以寫匿名內部類別
        sortedEntries.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));
        // 3.5 根據總數量降序排序 - 使用匿名內部類別
        sortedEntries.sort(new Comparator<Map.Entry<Integer, Integer>>() {
            @Override
            public int compare(Map.Entry<Integer, Integer> entry1, Map.Entry<Integer, Integer> entry2) {
                // 降序排序：用 entry2 的值比較 entry1 的值
                // 如果是升序，則是 entry1.getValue().compareTo(entry2.getValue());
                return entry2.getValue().compareTo(entry1.getValue());
            }
        });
        // 3.5.5
        // 定義一個自定義的 Comparator 類別
        // 傳入 ValueComparator 的實例，後續再 Collections.sort(entryList, new ValueComparator());
        class ValueComparator implements Comparator<Map.Entry<String, Integer>> {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                // 按值升序排序
                return o1.getValue().compareTo(o2.getValue());
                // 如果要按值降序排序，可以使用: return o2.getValue().compareTo(o1.getValue());
            }
        }


        // 4. 取前 n 名並放入新的 Map
        Map<Integer, Integer> topNMap = new LinkedHashMap<>(); // 使用 LinkedHashMap 保留 Top N 的順序
        for (int i = 0; i < Math.min(n, sortedEntries.size()); i++) {
            Map.Entry<Integer, Integer> entry = sortedEntries.get(i);
            topNMap.put(entry.getKey(), entry.getValue());
        }
        return topNMap;
    }

    // Task 5.3: 將高價值客戶 ID 映射到其名稱
    // 輸入: Set<Integer> highValueCustomerIds (高價值客戶的 ID 集合), List<Customer> allCustomers (所有客戶的數據)
    // 輸出: Map<Integer, String> (Key: 客戶 ID, Value: 客戶姓名) - 只包含高價值客戶
    // 限制: 使用傳統迴圈
    public static Map<Integer, String> mapHighValueCustomerIdsToNames(Set<Integer> highValueCustomerIds, List<Customer> allCustomers) {
        Map<Integer, String> highValueCustomerNamesMap = new HashMap<>();
        // 你的程式碼
        for (Integer customerId : highValueCustomerIds) {
            for (Customer customer : allCustomers) {
                if (customer.getCustomerId() == customerId) {
                    highValueCustomerNamesMap.put(customerId, customer.getCustomerName());
                    break; // 找到後就可以跳出內層迴圈
                }
            }
        }
        return highValueCustomerNamesMap;
    }

    // Task 5.4: 合併商品銷售總額與折扣
    // 輸入: Map<Integer, Double> totalSalesMap (商品銷售總額), Map<Integer, Double> productDiscountsMap (商品折扣)
    // 輸出: Map<Integer, Double> (修改後的 totalSalesMap，折扣會從銷售總額中扣除)
    // 邏輯: 遍歷 productDiscountsMap，將折扣值從 totalSalesMap 中對應的商品銷售額中扣除。
    //       如果 totalSalesMap 中沒有該商品，則將折扣值作為該商品的負銷售額（表示僅有折扣）。
    // 限制: 鼓勵使用 Map.merge()，也可以用傳統 if/else 邏輯。
    public static void combineSalesAndDiscounts(Map<Integer, Double> totalSalesMap, Map<Integer, Double> productDiscountsMap) {
        // 你的程式碼
        for (Map.Entry<Integer, Double> discountEntry : productDiscountsMap.entrySet()) {
            Integer productId = discountEntry.getKey();
            Double discountAmount = discountEntry.getValue();

            // 使用 merge 進行合併：
            // 如果 totalSalesMap 中有 productId，就從銷售額中減去折扣
            // 如果 totalSalesMap 中沒有 productId，就將折扣的負值作為其銷售額
            totalSalesMap.merge(productId, -discountAmount, (currentSales, discount) -> currentSales + discount);
            // 注意：這裡 discountAmount 已經是正值，所以要扣除需要先轉為負值
        }
    }
}


// --- 以下是必要的類別定義 ---
// 確保它們在你的 Java 專案中是可見的 (例如，在同一個檔案中，或獨立的 .java 檔案中)

class Product {
    private int productId;
    private String productName;
    private String category;

    public Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return "Product{" + "productId=" + productId + ", productName='" + productName + '\'' + ", category='" + category + '\'' + '}';
    }
}

class Customer {
    private int customerId;
    private String customerName;

    public Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public int getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }

    @Override
    public String toString() {
        return "Customer{" + "customerId=" + customerId + ", customerName='" + customerName + '\'' + '}';
    }
}

class Order {
    private int orderId;
    private int customerId;
    private double amount;

    public Order(int orderId, int customerId, double amount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
    }

    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return "Order{" + "orderId=" + orderId + ", customerId=" + customerId + ", amount=" + amount + '}';
    }
}

class OrderItem {
    int orderItemId;
    int orderId;
    int productId;
    int quantity;
    double pricePerItem;

    public OrderItem(int orderItemId, int orderId, int productId, int quantity, double pricePerItem) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public int getOrderItemId() { return orderItemId; }
    public int getOrderId() { return orderId; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getPricePerItem() { return pricePerItem; }

    @Override
    public String toString() {
        return "OrderItem{" + "orderItemId=" + orderItemId + ", orderId=" + orderId + ", productId=" + productId + ", quantity=" + quantity + ", pricePerItem=" + pricePerItem + '}';
    }
}