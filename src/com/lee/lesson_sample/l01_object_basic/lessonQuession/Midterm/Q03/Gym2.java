package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q03;

import java.util.Scanner;

public class Gym2 {
    String name;

    public Gym2(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }

    public void runFight() {
        Scanner scanner = new Scanner(System.in);

        Pokemon lastWinner = null;
        Pokemon newpokemon = null;
        int currentPokemonNum = 0;

        while (true) {
            System.out.println("請輸入寶可夢種類（Psyduck, Charizard, Bulbasaur ，或輸入 'exit' 以退出）：");
            String className = scanner.nextLine();
            if (className.equals("exit")) {
                if (lastWinner != null) {
                    System.out.println("沒人找你對戰，可憐");
                    System.out.println("目前寶可夢數量" + currentPokemonNum);
                    System.out.println(lastWinner.displayInfo());
                } else {
                    System.out.println("沒有人對戰，過氣遊戲。");
                    System.out.println("目前寶可夢數量" + currentPokemonNum);
                }
                break;
            }

            boolean isTypeLegal = (className.equals("Psyduck") || className.equals("Charizard") || className.equals("Bulbasaur"));
            if (!isTypeLegal) {
                System.out.println("無效的寶可夢種類。請重新輸入。");
                continue;
            }

            System.out.println("請輸入寶可夢名稱：");
            String pokemonName = scanner.nextLine();
            switch (className) {
                case "Psyduck":
                    newpokemon = new Psyduck(pokemonName);
                    currentPokemonNum++;
                    break;
                case "Charizard":
                    newpokemon = new Charizard(pokemonName);
                    currentPokemonNum++;
                    break;
                case "Bulbasaur":
                    newpokemon = new Bulbasaur(pokemonName);
                    currentPokemonNum++;
                    break;
            }

            if (currentPokemonNum < 2) {
                lastWinner = newpokemon;
                System.out.println("目前寶可夢數量" + currentPokemonNum);
                System.out.println("請輸入下一隻");
                continue; // 原本的寫法這裡不需要，因為我一開始迴圈條件就是true了，會自動問下去，直到>=2
            } else {
                boolean newWin = fight(newpokemon, lastWinner);
                lastWinner = newWin ? newpokemon : lastWinner;

                System.out.println("原本2隻寶可夢，活下來的是: " + lastWinner.getName());
                currentPokemonNum = 1;

                System.out.println("輸入YES繼續戰鬥，輸入NO結束");
                String yn = scanner.nextLine();
                switch (yn) {
                    case "YES":
                        continue;
                    case "NO":
                        System.out.println("最後活下來的是: " + lastWinner.getName());
                        System.out.println("總共有" + (lastWinner.getPokemonCount()-1) + "隻寶可夢死亡");
                        break;
                }
            }
            break;
        }

    }

    boolean fight(Pokemon p1, Pokemon p2) {
        // 接受兩個Pokemon 物件作為參數，根據以下規則決定勝者：
        // 等級高者勝，如果等級相同，則根據屬性決定勝者：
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
        System.out.println("*******" + getName() + "*******");
        System.out.println(p1.displayInfo());
        System.out.println();
        System.out.println(p2.displayInfo());
        System.out.print("****");
        for (int i = 1; i <= getName().length(); i++) {
            System.out.print("**");
        }
        System.out.println("****");

        return isPokemon1Win;
    }
}

