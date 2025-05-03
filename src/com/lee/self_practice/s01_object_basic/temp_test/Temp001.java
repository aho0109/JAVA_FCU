package com.lee.self_practice.s01_object_basic.temp_test;

import java.util.Arrays;
// 一直以來的錯誤認知:
//【X】變數若是參考資料型別，除非一開始就修飾 final，不然是可以改變指向的。
//【O】變數若是參考資料型別，且不是用 final 修飾，就可以在型別相容的前提下，或是兩者間有至少一層繼承關係且被賦值者是高層，即可改變指向。
public class Temp001 {
    public static void main(String[] args) {
        int[] a = new int[10];
        int[] b = new int[5];
        double[] c = new double[5];
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        a = b;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        //a = c;

    }
}
