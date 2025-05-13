package com.lee.Leetcode;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Duplicate {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,1,2,3};
        System.out.println(containsNearbyDuplicate(arr, 2));
    }
    static boolean containsNearbyDuplicate(int[] nums, int k) {
        boolean ans = true;
        // key放索引值，value放實際值
        TreeMap<Integer, Integer> treemap = new TreeMap<>();
        for(int i = 0; i < nums.length; i++) {
            treemap.put(i, nums[i]);
        }

        ArrayList<Integer> arrayList = (ArrayList<Integer>) treemap.keySet();
        for (int i: arrayList) {
            for (int j: arrayList) {
                if (i == j & ) {

                }
            }
        }

        return false;
    }
}
