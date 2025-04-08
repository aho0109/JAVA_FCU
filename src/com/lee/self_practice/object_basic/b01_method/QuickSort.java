package com.lee.self_practice.object_basic.b01_method;

import java.util.Arrays;
import java.util.Scanner;
import com.lee.self_practice.object_basic.b01_method.MethodOverLoad01;

public class QuickSort {
    // 撰寫一個使用遞迴的排序法—快速排序法。
    // 程式執行時會將散亂的整數,以快速排序法,將數字由小到大排序。
    public static void main(String[] args) {
        System.out.println("請指定號碼數");
        Scanner sc = new Scanner(System.in);
        int insert = sc.nextInt();

        // 第一組
        int[] lotto01 = new int[insert];
        for (int i = 0; i < lotto01.length; i++) {
            lotto01[i] = (int)(Math.random()*100);
        }

        System.out.println("第一組樂透碼:" + Arrays.toString(lotto01));
        qSort01(lotto01);
        System.out.println("第一組排序後:" + Arrays.toString(lotto01));

        // 第二組
        int[] lotto02 = new int[insert];
        for (int i = 0; i < lotto01.length; i++) {
            lotto02[i] = (int)(Math.random()*100);
        }
        System.out.println("第二組樂透碼:" + Arrays.toString(lotto02));
        System.out.println("第二組排序後:" + Arrays.toString(qSort02(lotto02)));
    }

    static void qSort01(int[] a) {
        MethodOverLoad01.sort(a);
    }

    static int[] qSort02(int[] a) {
        MethodOverLoad01.sort(a);
        return a;
    }
}
