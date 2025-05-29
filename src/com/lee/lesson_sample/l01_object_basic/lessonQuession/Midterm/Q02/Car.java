package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q02;

public class Car {
    private final String name ;
    private final String model;
    private final int horsepower;
    private final int boost; // 加速劑數量

    // 接收賽車名稱作為參數，並在建構子內呼叫CarUtil 的靜態方法初始化 車款、馬力、加速劑。
    public Car(String name) {
        this.name = name;
        this.model = CarUtil.getRandomModel();
        this.boost = CarUtil.getRandomBoost();
        this.horsepower = CarUtil.getRandomHorsePower();
    }

    // 計算使用所有加速劑後的最終馬力，每個加速劑增加 5 馬力。
    public int getFinalHorsePower() {
        return this.horsepower + (this.boost * 5);
    }

    public String toString() {
        return "【名稱】" + name  +
                "【車款】" + model +
                "【加速劑數量】" + boost;
    }

    public String simpleInfo() {
        return this.name + "(" + this.model + ")" + "\n"
                + "馬力: " + this.horsepower + "，加速劑數量: " + this.boost;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public int getBoost() {
        return boost;
    }
}




