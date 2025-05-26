package com.lee.self_practice.s01_object_basic.Strings;

public class StringPractice01 {
    public static void main(String[] args) {
        String strA = new String("我"); // 2個新物件，1個放進字串池，1個heap區
        String strB = new String("是"); // 2個新物件，1個放進字串池，1個heap區

        String strAB = strA + strB; // 等同於
        // String strAB = new String("我是");
        String simpleStrAB = "我是"; // 若字串池有，參考到他。若無，1個新物件，且放進字串池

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
