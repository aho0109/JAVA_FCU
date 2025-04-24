package com.lee.self_practice.object_basic.b99_map;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        String[] str = new String[]{"man", "bear", "pig"};
        //Map<String, Integer> map = new TreeMap<>();
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("man", 50);
        map.put("bear", 30);
        map.put("pig", 20);
        System.out.println(map.keySet());
    }

}
