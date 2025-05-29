package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q02;

public class Track {
    public static void race(Car car1, Car car2) {
        String car1Info = car1.simpleInfo();
        String car2Info = car2.simpleInfo();

        int finalHorsePower1 = car1.getFinalHorsePower();
        int finalHorsePower2 = car2.getFinalHorsePower();

        boolean isFinalHorsePowerEqual = (finalHorsePower1 == finalHorsePower2);
        boolean isModelEqual = car1.getModel().equals(car2.getModel());
        boolean isCar1Win = false;

        if (isFinalHorsePowerEqual) {
            if (isModelEqual) {
                // 若車款也相同：隨機選擇一台賽車勝出。
                isCar1Win = Math.random() > 0.5;
            } else {
                // 若馬力相同：車款優劣排序：Sports Car > Sedan > SUV。
                isCar1Win = CarUtil.getModelPriority(car1.getModel()) > CarUtil.getModelPriority(car2.getModel());
            }
        } else {
            // 先比最終馬力：用完加速劑後的馬力高者勝出。
            isCar1Win = finalHorsePower1 > finalHorsePower2;
        }

        System.out.println(car1Info + "\n");
        System.out.println(car2Info + "\n");
        System.out.println("比賽結束！\n" + "獲勝者是:");
        System.out.println(isCar1Win?
                car1.getName() + "(" + car1.getModel() + ")，馬力：" + car1.getHorsepower():
                car2.getName() + "(" + car2.getModel() + ")，馬力：" + car2.getHorsepower());
    }
}
