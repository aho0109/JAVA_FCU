package com.lee.Leetcode;

import java.util.*;

// 給定面積，符合以下條件
// L >= W
// 陣列輸出[L, W]差距最小的組合
public class L492_Construct_the_rectangle {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(test00(122122)));
        System.out.println(Arrays.toString(test01(122122)));

    }

    static int[] test00(int area) {
        int L;
        int W;
        LinkedHashMap<Integer, Integer> linkedhashMap = new LinkedHashMap<>();
        for (L = 1; L*L <= area; L++) {
            if (area%L == 0) {
                W = area/L;
                linkedhashMap.putFirst(L, W);
            }
        }
        System.out.println(linkedhashMap);
        // 注意順序
        return new int[]{linkedhashMap.firstEntry().getValue(), linkedhashMap.firstEntry().getKey()};
    }

    static int[] test01(int area) {
        int L;
        int W;
        int[] ans = new int[2];
        for (W = (int) Math.sqrt(area); W >= 1; W--) {
            if (area%W == 0) {
                L = area/W;
                ans[0] = L;
                ans[1] = W;
                return ans;
            }
        }
        return ans;
    }
}


