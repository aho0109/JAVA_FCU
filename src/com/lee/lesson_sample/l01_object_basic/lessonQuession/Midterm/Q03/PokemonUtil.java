package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q03;

public class PokemonUtil {
    static final int MAX_LEVEL = 20;
    static final int MAX_CANDY = 100;

    static String generateType() {
        int randomNumber = (int) (Math.random() * 3);
        return switch (randomNumber) {
            case 0 -> "Fire";
            case 1 -> "Water";
            case 2 -> "Grass";
            default -> "Unknown";
        };
    }

    static int generateLevel() {
        return (int)(Math.random()*MAX_LEVEL) + 1;
    }

    static int generateCandy() {
        return (int)(Math.random()*MAX_CANDY) + 1;
    }

}
