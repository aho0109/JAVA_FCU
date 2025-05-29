package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入寶可夢類別名稱（Psyduck, Charizard, Bulbasaur ，或輸入 'exit' 以退出）：");
        String className = scanner.nextLine();
        if (className.equals("exit")) {
            System.out.println("退出遊戲。");
            return;
        } else if (!className.equals("Psyduck") &&
                   !className.equals("Charizard") &&
                   !className.equals("Bulbasaur")) {
            System.out.println("無效的寶可夢類別名稱。請重新輸入。");
            return;
        } else {
            System.out.println("請輸入寶可夢名稱：");
            String pokemonName = scanner.nextLine();
            Pokemon pokemon = new Pokemon(pokemonName);
        }
        // 根據寶可夢類別名稱創建一隻新的 `Pokemon` 的子類別物件，並將其與前一隻獲勝的寶
        // 可夢進行對戰。
        // 在每次對戰後，根據獲勝的寶可夢更新上一隻獲勝的寶可夢。
        // 當使用者輸入 `exit` 時，退出遊戲，並印出最後勝利的寶可夢名稱、屬性、等級、類別名稱與總共創建的寶可夢數量。
        Pokemon lastWinner = null;
        while (true) {
            System.out.println("請輸入寶可夢類別名稱（Psyduck, Charizard, Bulbasaur ，或輸入 'exit' 以退出）：");
            className = scanner.nextLine();
            if (className.equals("exit")) {
                if (lastWinner != null) {
                    System.out.println("最後勝利的寶可夢資訊：");
                    System.out.println(lastWinner.displayInfo());
                } else {
                    System.out.println("沒有寶可夢參加對戰。");
                }
                break;
            } else if (!className.equals("Psyduck") &&
                       !className.equals("Charizard") &&
                       !className.equals("Bulbasaur")) {
                System.out.println("無效的寶可夢類別名稱。請重新輸入。");
                continue;
            } else {
                System.out.println("請輸入寶可夢名稱：");
                pokemonName = scanner.nextLine();
                Pokemon pokemon = switch (className) {
                    case "Psyduck" -> new Psyduck(pokemonName);
                    case "Charizard" -> new Charizard(pokemonName);
                    case "Bulbasaur" -> new Bulbasaur(pokemonName);
                    default -> throw new IllegalStateException("Unexpected value: " + className);
                };

                if (lastWinner != null) {
                    Gym gym = new Gym();
                    gym.fight(lastWinner, pokemon);
                    lastWinner = pokemon; // 更新上一隻獲勝的寶可夢
                } else {
                    lastWinner = pokemon; // 第一隻寶可夢成為獲勝者
                }
            }
        }
    }
}
