package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q03;

import java.util.Scanner;

// 根據寶可夢類別名稱創建一隻新的 `Pokemon` 的子類別物件，並將其與前一隻獲勝的寶可夢進行對戰。
// 在每次對戰後，根據獲勝的寶可夢更新上一隻獲勝的寶可夢。
// 當使用者輸入 `exit` 時，退出遊戲，並印出最後勝利的寶可夢名稱、屬性、等級、類別名稱與總共創建的寶可夢數量。
public class Main {
    public static void main(String[] args) {
        // Gym版
        //run();

        //Gym2版
        Gym2 gym2 = new Gym2("又是種類名稱又是名稱的，你搞得我好亂啊");
        gym2.runFight();
    }

    static void run() {
        Scanner scanner = new Scanner(System.in);

        Gym gym = new Gym("又是種類名稱又是名稱的，你搞得我好亂啊");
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
                boolean newWin = gym.fight(newpokemon, lastWinner);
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


}
