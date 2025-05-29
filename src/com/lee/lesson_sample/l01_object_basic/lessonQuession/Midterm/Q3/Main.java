package com.lee.lesson_sample.l01_object_basic.lessonQuession.Midterm.Q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Pokemon pokemon = new Psyduck("操");
        //System.out.println(pokemon.getType());
        //Pokemon pokemon1 = new Charizard("幹");
        //System.out.println(pokemon1.getType());

        run();
    }

    static void run() {
        Scanner scanner = new Scanner(System.in);
        // 根據寶可夢類別名稱創建一隻新的 `Pokemon` 的子類別物件，並將其與前一隻獲勝的寶可夢進行對戰。
        // 在每次對戰後，根據獲勝的寶可夢更新上一隻獲勝的寶可夢。
        // 當使用者輸入 `exit` 時，退出遊戲，並印出最後勝利的寶可夢名稱、屬性、等級、類別名稱與總共創建的寶可夢數量。
        Gym gym = new Gym("e04");
        Pokemon lastWinner = null;
        Pokemon newpokemon = null;
        //int curentPokemonNum = Pokemon.getPokemonCount();
        //System.out.println(curentPokemonNum);
        while (true) {
            System.out.println("請輸入寶可夢種類（Psyduck, Charizard, Bulbasaur ，或輸入 'exit' 以退出）：");
            String className = scanner.nextLine();
            if (className.equals("exit")) {
                if (lastWinner != null) {
                    System.out.println("最後勝利的寶可夢資訊：");
                    System.out.println(lastWinner.displayInfo());
                } else {
                    System.out.println("沒有寶可夢參加對戰，退出遊戲。");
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
                    break;
                case "Charizard":
                    newpokemon = new Charizard(pokemonName);
                    break;
                case "Bulbasaur":
                    newpokemon = new Bulbasaur(pokemonName);
                    break;
            }
            int curentPokemonNum = newpokemon.getPokemonCount();

            if (curentPokemonNum < 2) {
                lastWinner = newpokemon;
                System.out.println("目前寶可夢數量" + curentPokemonNum);
                System.out.println("請輸入下一隻");
                continue; // 不需要，因為我一開始迴圈條件就是true了，會自動問下去，直到>=2
            } else {
                boolean newWin = gym.fight(newpokemon, lastWinner);
                lastWinner = newWin ? newpokemon : lastWinner;
                break;
            }

        }
        System.out.println(lastWinner.displayInfo());
    }


}
