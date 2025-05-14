package com.lee.self_practice.s04_cm.Practice0514;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 改成<Integer, Product>更接近實務上寫法
public class Backend0514_01 {
    public static void main(String[] args) {
        Product product01 = new Product(1, "apple");
        Product product02 = new Product(2, "toy");
        Product product03 = new Product(3, "computer");
        Product product04 = new Product(4, "jacket");
        Product product05 = new Product(5, "water");
        Product product06 = new Product(6, "sword");
        List<Product> list = List.of(product01, product02, product03, product04, product05);
        //list.add(product06); // List.of(...)、Map.of(...)、Set.of(...)等of系列的，都是不可變動的物件
        Map<Integer, String> map = convertProductListToMap(list);
        System.out.println(map);
        map.put(product06.getProductId(), product06.getProductName());
        System.out.println(map);
    }

    // 將每個 Product 物件的 id 作為鍵，Product 物件本身作為值，放入一個新的Map中
    static Map<Integer, String> convertProductListToMap(List<Product> list) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        for (Product prd: list) {
            hashMap.put(prd.getProductId(), prd.getProductName());
        }
        return hashMap;
    }
}

class Product {
    int productId;
    String productName;

    Product() {}
    Product(int i, String s) {
        this.productId = i;
        this.productName = s;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }
}
