package com.lee.self_practice.s00_basic;

public class PlayGround_basic {

    public static void main(String[] args) {
//        testEqual();
//        testEqual02();
        testString();
    }

    static void testEqual(){
        int a = 5;
        int b = 5;
        if (a == b) {
            System.out.println("a 和 b 相等");
        }

        Integer bigA = 50;
        Integer bigB = 50;
        Integer bigC = Integer.valueOf("50");

        System.out.println("bigA == bigC: " + (bigA == bigC)); // true，因為在 -128 到 127 範圍內會使用快取
        System.out.println("bigA.equals(bigC): " + bigA.equals(bigC)); // true，值相等

    }

    static void testEqual02(){
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new  String("hello");
        System.out.println("s1 == s2:" + (s1 == s2)); // true，因為字串常量池的緣故
        System.out.println("s1.equals(s2):" + s1.equals(s2));
        System.out.println("s1 == s3:" + (s1 == s3)); // false，s3 是新建的物件
        System.out.println("s1.equals(s3):" + s1.equals(s3));
    }

    static void testString(){
        String s1 = "hello";
        StringBuilder sbd = new StringBuilder("hello");
        StringBuffer sbf = new StringBuffer("hello");

        String s2 = s1 + " world"; // 產生新字串物件，"world" 會被加到常量池中
        String s3 = "hello world";
        String s4 = "hello" + " " + "world"; // 編譯期優化，直接變成 "hello world" (常數摺疊)
        StringBuilder sbd2 = sbd.append(" world"); // 修改原本的 StringBuilder 物件
        StringBuffer sbf2 = sbf.append(" world"); // 修改原本的 StringBuffer 物件

        System.out.println("s2 == s3:" + (s2 == s3));
        System.out.println("s2 == s4:" + (s2 == s4));
        System.out.println("s3 == s4:" + (s3 == s4));
        System.out.println("sbd == sbd2:" + (sbd == sbd2));
        System.out.println("sbf == sbf2:" + (sbf == sbf2));
    }


}
