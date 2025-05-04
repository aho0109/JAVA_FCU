package com.lee.lesson_sample.l01_object_basic.lessonQuession;

public class Con0429_2 {
    public static void main(String[] args) {
        Pokemon p01 = new Pokemon();
        Pokemon p02 = new Pokemon("二號", 10);
        Pokemon p03 = new Pokemon("三號", 999, 999, 999);

        System.out.println(p01.printPokemon());
        System.out.println(p02.printPokemon());
        System.out.println(p03.printPokemon());
    }
}

class Pokemon {
    private String name;
    private int cp;
    private int hp;
    private int candy;

    Pokemon() {
    }

    Pokemon(String str, int c) {
        this.name = str;
        cp = 20;
        hp = 100;
        this.candy = c;
    }

    Pokemon(String str, int a, int b, int c) {
        this.name = str;
        this.cp = a;
        this.hp = b;
        this.candy = c;
    }

    public String printPokemon() {
        return "名字：" + name + "\n" +
                "cp：" + cp + "\n" +
                "hp：" + hp + "\n" +
                "candy：" + candy + "\n";
    }

}