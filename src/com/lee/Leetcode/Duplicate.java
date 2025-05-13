package com.lee.Leetcode;

import java.util.*;

public class Duplicate {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,1,2,3};
        System.out.println(containsNearbyDuplicate(arr, 2));
    }
    static boolean containsNearbyDuplicate(int[] nums, int k) {
        // key放索引值，value放實際值
        HashMap<Integer, Integer> hashmap = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            hashmap.put(i, nums[i]);
        }

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int i: nums) {
            priorityQueue.add(i);
        }

        int a = priorityQueue.poll();
        int b = priorityQueue.poll();
        if(a == b & ) {

        }
        return false;
    }
}
