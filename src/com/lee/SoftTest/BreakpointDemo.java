package com.lee.SoftTest;

import java.util.Scanner;

public class BreakpointDemo {

    public static void main(String[] args) {
        computeArea();
    }

    public static void computeArea() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter diameter: ");
        int diameter = input.nextInt();

        double area = Math.PI * Math.pow(diameter / 2, 2);
        System.out.println(area);
    }
}