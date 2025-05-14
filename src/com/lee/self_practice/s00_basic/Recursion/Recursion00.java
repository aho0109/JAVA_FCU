package com.lee.self_practice.s00_basic.Recursion;
// https://www.dcard.tw/f/softwareengineer/p/236823531
public class Recursion00 {
    static void ptintline() {
        System.out.println("===========================");
    }

    public static void main(String[] args) {
        test00(10);
        System.out.println(test01(10));
        ptintline();
        test10(2, 5);
        System.out.println(test11(2, 5));
        ptintline();
        test20(5);
        System.out.println(test21(5));
        ptintline();
        test30(5, 8);
        System.out.println(test31(5, 8));
    }

    // origin，1*2*3...*9*10
    static void test00(int a) {
        int ans = 1;
        for (int i = 1; i <= a; i++) {
            ans = ans*i;
        }
        System.out.println(ans);
    }
    // 遞迴版
    static int test01(int a) {
        if (a == 1 || a == 0) {
            return 1;
        }
        return a*test01(a-1);
    }

    // 指數運算，a的b次方
    static void test10(int a, int b) {
        int ans = 1;
        // 是１不是０
        for (int i = 1; i <= b; i++) {
            ans = ans*a;
        }
        System.out.println(ans);
    }
    static long test11(int a, int b) {
        if (b == 0) {
            return 1;
        }
        return a*test11(a, b-1);
    }

    // 計算首項為1及公差均為1，且末項為任意正整數的等差級數
    // 若使用者輸入3，螢幕會印出6，因為1+2+3=6
    static void test20(int a) {
        int ans = 0;
        for (int i = 1; i <= a; i++) {
            ans = ans + i;
        }
        System.out.println(ans);
    }
    static int test21(int a) {
        if (a <= 1) {
            return 1;
        }
        return a+test21(a-1);
    }

    // 用遞迴計算首項及末項均為任意整數且公差為1的等差級數，首<末
    static void test30(int a, int b) {
        int ans = 0;
        for (int i = a; i <= b; i++) {
            ans = ans + i;
        }
        System.out.println(ans);
    }
    static int test31(int a, int b) {
        if (a == b) {
            return a;
        }
        return a + test31(a+1, b);
    }


}
