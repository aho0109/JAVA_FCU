package com.lee.lesson_sample.object_basic;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        test();
    }

    static void test() {
        Scanner sc = new Scanner(System.in);
        System.out.println("輸入成績");
        while (true) {
            try {
                int insert = sc.nextInt();
                if (insert < 0) {
                    System.out.println("成績不在合理範圍內！！");
                }else if (insert < 60) {
                    System.out.println("F");
                }else if (insert < 70) {
                    System.out.println("D");
                } else if (insert < 80) {
                    System.out.println("C");
                } else if (insert < 90) {
                    System.out.println("B");
                }else if (insert <= 100 ){
                    System.out.println("A");
                }else {
                    System.out.println("成績不在合理範圍內！！");
                }
            }catch (InputMismatchException e) {
                System.out.println("正整數please");
                sc.next();
            }
        }






    }
}
