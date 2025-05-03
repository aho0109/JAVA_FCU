package com.lee.self_practice.s01_object_basic.b01_method;

import java.util.Scanner;

// 遞回，肯定會在方法中呼叫自己
// 用遞回求乘階
public class Recursive02 {
    public static void main(String[] args) {
        Counter counter = new Counter();
        Scanner sc = new Scanner(System.in);
        System.out.println("請指定起始數字");
        long l = counter.factorial(sc.nextInt());
        System.out.println(l);
    }
}

class Counter {
    //int start;

    long factorial(int a) {
        //if (a == 1) return 1; // 錯!!!!
        if (a == 0) return 1; // 這才對!!!
        return a*factorial(a-1);
    }
}
