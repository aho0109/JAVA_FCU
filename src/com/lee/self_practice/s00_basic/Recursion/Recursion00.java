package com.lee.self_practice.s00_basic.Recursion;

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
    }
    // origin
    // 1*2*3...*9*10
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
}
