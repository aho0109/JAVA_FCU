package com.lee.self_practice.s01_object_basic.Strings;

public class StringPractice01 {
    public static void main(String[] args) {
        String strA = new String("我"); // 新物件0
        String strB = new String("是"); // 新物件

        String strAB = strA + strB; // 不確定
        String simpleStrAB = "我是"; // 新物件，且放進字串池

        System.out.println(strAB);
        System.out.println(simpleStrAB);

        System.out.println(strAB == simpleStrAB ? "Y": "N"); //
        System.out.println(strAB.getClass().getSimpleName());
        System.out.println(simpleStrAB.getClass().getSimpleName());

        String strX = "我" + strB;
        System.out.println(strX == simpleStrAB ? "Y": "N");

        String strY = "我" + new String("是");
        System.out.println(strY == simpleStrAB ? "Y": "N");

    }
}
