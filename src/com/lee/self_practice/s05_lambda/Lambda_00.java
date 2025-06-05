package com.lee.self_practice.s05_lambda;

public class Lambda_00  {
    public static void main(String[] args) {
        SingleMethodInterface smi = () -> {
            System.out.println("安安");
        };
        smi.method1();
    }
}
