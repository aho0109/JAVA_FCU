package com.lee.self_practice.object_basic.b03_extends.textbook_practice;

import java.util.Arrays;

public class LandPractice {
    public static void main(String[] args) {
        Land circle777 = new Circle(5);
        Land rectangle777 = new Rectangle(7, 8);
        Land triangle777 = new Triangle(9, 10);

        System.out.println("圓形面積" + circle777.area());
        System.out.println("矩形面積" + rectangle777.area());
        System.out.println("三角面積" + triangle777.area());

        Utility utility = new Utility();
        String[] ans = utility.maxOne(circle777, rectangle777, triangle777);
        System.out.println("最大是" + ans[0] + "，他的面積是" + ans[1]);

        System.out.println("最大是"
                            + utility.maxOne02(circle777, rectangle777, triangle777).getClass().getSimpleName()
                            + "，他的面積是"
                            + utility.maxOne02(circle777, rectangle777, triangle777).area());
    }
}

class Land {
    double area() {
        return 0;
    }
}

class Circle extends Land {
    private double radius;

    // 給外部設定r方式之一   建構子(引數)
    Circle(double r) {
        this.radius = r;
    }

    // 給外部設定r方式之二   setter(引數)
    void setRadius(double r) {
        this.radius = r;
    }

    // 我很常錯==，這是方法的多載，不是覆寫
    // 方法簽名完全相同，才是覆寫!!!!!!!!!!!!!!!!!!!!!!
    //double area(double r) {
    //    this.radius = r;
    //    return r*r*3.14;
    //}

    @Override
    double area() {
        return radius*radius*3.14;
    }
}

class Rectangle extends Land {
    double width;
    double heigh;
    Rectangle(double w, double h) {
        this.width = w;
        this.heigh = h;
    }
    @Override
    double area() {
        return width*heigh;
    }
}

class Triangle extends Land {
    double base;
    double heigh;
    Triangle(double b, double h) {
        this.base = b;
        this.heigh = h;
    }
    @Override
    double area() {
        return base*heigh/2;
    }
}

// 多寫一個Utility類別，處理輸出最大面積者
class Utility {
    // 找出面積最大者
    String[] maxOne(Land...lan) {
        double max = 0;
        Land maxLand = null;
        for (Land l: lan) {
            if (l.area() > max) {
                max = l.area();
                maxLand = l;
            }
        }
        return new String[]{maxLand.getClass().getSimpleName(), String.valueOf(max)};
    }

    // 找出面積最大者
    Land maxOne02(Land...lan) {
        double max = 0;
        Land maxLand = null;
        for (Land l: lan) {
            if (l.area() > max){
                max = l.area();
                maxLand = l;
            }
        }
        return maxLand;
    }


}