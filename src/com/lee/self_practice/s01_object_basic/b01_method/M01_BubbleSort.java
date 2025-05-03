package com.lee.self_practice.s01_object_basic.b01_method;

import java.util.Arrays;

public class M01_BubbleSort {
    // 試撰寫一個擁有將陣列元素由小到大排序的 bSort()方法
    // 先將尚未排序的陣列元素顯示出來,接著將整個陣列傳給 bSort()方法進行排序,
    // 最後將排序後結果傳回呼叫敘述,並顯示排序後陣列元素值。
    public static void main(String[] args) {
        int[] intArr = new int[]{5, 88, 6, 7, 42, 90, 35};
        bSort(intArr);
        System.out.println(Arrays.toString(intArr));
    }

    static void bSort(int[] x) {
        for (int i = 0; i < x.length-1; i++) {
            for (int j = 0; j < x.length-1-i; j++) {
                int temp = 0;
                if (x[j] > x[j+1]) {
                    temp = x[j];
                    x[j] = x[j+1];
                    x[j+1] = temp;
                }
            }
        }
    }
}
