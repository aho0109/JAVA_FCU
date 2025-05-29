package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q02;

public class CarUtil {
    // 隨機回傳 "Sports Car"、"Sedan" 或 "SUV"。
    public static String getRandomModel() {
        int randomNumber = (int) (Math.random() * 3);
        return switch (randomNumber) {
            case 0 -> "Sports Car";
            case 1 -> "Sedan";
            case 2 -> "SUV";
            default -> "Unknown";
        };
    }
    // 隨機生成 150~200 之間的馬力。
    public static int getRandomHorsePower() {
        return 150 + (int) (Math.random() * 51);
    }
    // 隨機生成 0~3 之間的加速劑數量。
    public static int getRandomBoost() {
        return (int) (Math.random() * 4);
    }

    // Sports Car > Sedan > SUV。
    public static int getModelPriority(String carModel) {
        return switch (getRandomModel()) {
            case "Sports Car" -> 3;
            case "Sedan" -> 2;
            case "SUV" -> 1;
            default -> 0;
        };
    }
}