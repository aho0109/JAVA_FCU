package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q3;

public class Gym {
    String name;

    public Gym(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }

    boolean fight(Pokemon p1, Pokemon p2) {
        // 接受兩個Pokemon 物件作為參數，根據以下規則決定勝者：
        // 如果 pokemon1 的等級高於 pokemon2，則 pokemon1獲勝。
        // 如果 pokemon2 的等級高於 pokemon1，則 pokemon2獲勝。
        // 如果等級相同，則根據屬性決定勝者：
        // Fire 贏 Grass
        // Grass 贏 Water
        // Water 贏 Fire

        // 如果屬性相同，則隨機選一位勝者。
        boolean isLevelEqual = (p1.getLevel() == p2.getLevel());
        boolean isTypeEqual = p1.getType().equals(p2.getType());
        boolean isPokemon1Win = false;

        if (isLevelEqual) {
            if (isTypeEqual) {
                isPokemon1Win = Math.random() > 0.5;
            } else {
                switch (p1.getType()) {
                    case "Fire" -> isPokemon1Win = p2.getType().equals("Grass");
                    case "Grass" -> isPokemon1Win = p2.getType().equals("Water");
                    case "Water" -> isPokemon1Win = p2.getType().equals("Fire");
                }
            }
        } else {
            isPokemon1Win = p1.getLevel() > p2.getLevel();
        }
        System.out.println("*******雙方數值*******");
        System.out.println("*  " + p1.displayInfo() + "  *");
        System.out.println("*  " + p2.displayInfo() + "  *");
        System.out.println("*********************");

        return isPokemon1Win;
    }
}

