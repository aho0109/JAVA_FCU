package com.lee.Leetcode;

import java.util.*;

public class Duplicate {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,1,2,3};
        System.out.println(containsNearbyDuplicate(arr, 2));
    }
    static boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> hashmap = new HashMap<>();
        // key放值，value放index
        for(int i = 0; i < nums.length; i++) {
            // 如果已經有該值，就進行index比較
            // 因為有的話，該值對應的index肯定是比較前面的，肯定比i小
            if(hashmap.containsKey(nums[i])){
                int val = i - hashmap.get(nums[i]);
                if(val<=k) return true;
            }
            hashmap.put(nums[i],i);
        }
        return false;
    }


    static boolean test00(int[] nums, int k) {
        // key放索引值，value放實際值
        HashMap<Integer, Integer> hashmap = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            hashmap.put(i, nums[i]);
        }

        for(Map.Entry<Integer, Integer> entI: hashmap.entrySet()) {
            int indexA = entI.getKey();
            int dataA = entI.getValue();
            for(Map.Entry<Integer, Integer> entJ: hashmap.entrySet()) {
                int indexB = entJ.getKey();
                int dataB = entJ.getValue();

                if(indexA != indexB & dataB == dataA & Math.abs(indexA-indexB) <= k) {
                    return true;
                }
            }
        }
        return false;
    }
}
