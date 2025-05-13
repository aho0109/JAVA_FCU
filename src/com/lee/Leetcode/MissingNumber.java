package com.lee.Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
// 給一個長度為 n 的陣列，
// 裡面存放 0 ~ n 之間的 n 個不同數字，
// 代表在 0 ~ n 之間少了一個數字，要把缺的那個數字找出來。
public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = new int[]{0, 1, 2, 4, 5};
        ans00(arr);
    }

    // for迴圈只要不是套娃，時間複雜度是O(n)，套娃才會O(n²)
    static int ans00(int[] nums) {
        int arr[] = new int[nums.length+1];
        for(int i=0; i<nums.length; i++){
            arr[nums[i]]++;
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 0) return i;
        }
        return 0;
    }

    // 數學公式
    // 利用 0 + 1 + 2 + ... + n 的總和，減掉 陣列內所有數字的總和，即得到缺的數字。
    //
    static int ans01(int[] nums) {
        int arr[] = new int[nums.length+1];
        for(int i=0; i<nums.length; i++){
            arr[nums[i]]++;
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 0) return i;
        }
        return 0;
    }



    static int test00(int[] nums) {
        HashSet<Integer> hashset = new HashSet<>();
        for (int i : nums) {
            hashset.add(i);  // 把所有數字放進 hashset
        }
        for (int i = 0; i <= nums.length; i++) {  // 注意這裡是 <= nums.length，因為範圍是 0~n
            if (!hashset.contains(i)) {
                return i;  // 找到缺少的數字就回傳
            }
        }
        return -1;  // 理論上不會到這行，但為了語法完整性放著
    }
}
