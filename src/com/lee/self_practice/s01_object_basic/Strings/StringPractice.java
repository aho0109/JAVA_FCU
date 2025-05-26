package com.lee.self_practice.s01_object_basic.Strings;

public class StringPractice {
    public static void main(String[] args) {
        String s00 = "我是傳奇";
        String s01 = new String("我是傳奇");
        String s02 = new String("我是傳奇");

        System.out.println(s00 == s01 ? "是": "否");
        System.out.println(s00.equals(s01)? "是": "否");
        System.out.println(s01 == s02 ? "是": "否");
        System.out.println("=================================");

        char[] chars00 = new char[]{'s', 't', 'a', 'r'};
        System.out.println(chars00);
        System.out.println(chars00.toString());

        char[] chars01 = {'s', 't', 'a', 'r'};
        System.out.println(chars01);
        System.out.println(chars01.toString());

        System.out.println("=================================");

        String ss00 = new String(chars00);
        System.out.println(ss00);
        System.out.println(ss00.toString());

        String ss01 = new String(chars01);
        System.out.println(ss01);
        System.out.println(ss01.toString());

        int[] intarr = {1, 2, 3, 4, 5};
        System.out.println(intarr);

        System.out.println("=================================");

        char c00 = 'a';
        char c01 = 'a';
        System.out.println('a');
        System.out.println(c00);
        System.out.println(c00 == c01? "是": "否");

    }
}
