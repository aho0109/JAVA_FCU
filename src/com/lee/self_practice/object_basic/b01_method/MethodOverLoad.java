package com.lee.self_practice.object_basic.b01_method;

import java.util.Scanner;
// 撰寫兩個名稱皆為max的靜態方法(方法多載),
// 第一個max()方法用來取多個個整數中的最大值,
// 第二個max()方法用來取得 double 陣列中的最大值。

class MethodOverLoad01 {
    // 撰寫兩個名稱皆為max的靜態方法(方法多載),
    // 第一個max()方法用來取多個個整數中的最大值,
    // 第二個max()方法用來取得 double 陣列中的最大值。
    public static void main(String[] args) {
        int a = 100;
        int b = 50;
        int c = 40;
        int d = 999;
        int e = 88;
        double[] douArry = new double[]{20.3, 88.41, 9.2, 46.987};

        max(a, b, c, d, e);
        max(douArry);
    }

    static void max(int ...a) {
        // ...a等同將不定個數的引數，組合成一個陣列
        //for (int i = 0; i < a.length-1; i++) {
        //    for (int j = 0; j < a.length-1-i; j++) {
        //        int t = 0;
        //        if (a[j] > a[j+1]) {
        //            t = a[j];
        //            a[j] = a[j+1];
        //            a[j+1] = t;
        //        }
        //    }
        //}
        sort(a);
        System.out.println(a[a.length-1]);
    }

    static void max(double[] da) {
        //for (int i = 0; i < da.length-1; i++) {
        //    for (int j = 0; j < da.length-1-i; j++) {
        //        double t = 0;
        //        if (da[j] > da[j+1]) {
        //            t = da[j];
        //            da[j] = da[j+1];
        //            da[j+1] = t;
        //        }
        //    }
        //}
        sort(da);
        System.out.println(da[da.length-1]);
    }

    static void sort(int[] a) {
        for (int i = 0; i < a.length-1; i++) {
            for (int j = 0; j < a.length-1-i; j++) {
                int t = 0;
                if (a[j] > a[j+1]) {
                    t = a[j];
                    a[j] = a[j+1];
                    a[j+1] = t;
                }
            }
        }
    }

    static void sort(double[] a) {
        for (int i = 0; i < a.length-1; i++) {
            for (int j = 0; j < a.length-1-i; j++) {
                double t = 0;
                if (a[j] > a[j+1]) {
                    t = a[j];
                    a[j] = a[j+1];
                    a[j+1] = t;
                }
            }
        }
    }
}

public class MethodOverLoad {
    public static void main(String[] args) {
        int a = 100;
        int b = 50;
        int c = 40;
        int d = 999;
        int e = 88;
        double[] douArry = new double[]{20.3, 88.41, 9.2, 46.987};

        System.out.println("多載其一" + max(a, b, c, d, e));
        System.out.println("多載其二" + max(douArry));
    }

    // 兩種max方法多載
    static int max(int ...a) {
        sort(a);
        return a[a.length-1];
    }

    static double max(double[] da) {
        sort(da);
        return da[da.length-1];
    }

    // 兩種sort方法多載
    static void sort(int[] a) {
        int max = a[0];
        for (int i = 0; i < a.length-1; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
    }

    static void sort(double[] a) {
        for (int i = 0; i < a.length-1; i++) {
            for (int j = 0; j < a.length-1-i; j++) {
                double t = 0;
                if (a[j] > a[j+1]) {
                    t = a[j];
                    a[j] = a[j+1];
                    a[j+1] = t;
                }
            }
        }
    }
}
