package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0515;

public class BattleGround {
    public static void main(String[] args) {
        Psyduck psyduck00 = new Psyduck("薑母鴨");
        System.out.println(psyduck00.toString());
//        psyduck00.addCandy(20);
//        psyduck00.increaseAttack();
//        psyduck00.increaseDefence();
//        psyduck00.levelUp();

        System.out.println("===========");

        Pikachu pikachu00 = new Pikachu("賴皮");
        System.out.println(pikachu00.toString());
//        pikachu00.addCandy(20);
//        pikachu00.increaseAttack();
//        pikachu00.increaseDefence();
//        pikachu00.levelUp();

        System.out.println("===========");

        Turtle turtle00 = new Turtle("消防車");
        System.out.println(turtle00.toString());
//        turtle00.addCandy(20);
//        turtle00.increaseAttack();
//        turtle00.increaseDefence();
//        turtle00.levelUp();

        System.out.println("===========");

        fight(pikachu00, turtle00);

    }

    static void fight(Pokemon p1, Pokemon p2) {
        int p1Level = p1.getLevel();
        int p2Level = p2.getLevel();
        int p1Attack = p1.getAttack();
        int p2Attack = p2.getAttack();
        int p1Defence = p1.getDefence();
        int p2Defence = p2.getDefence();
        boolean isP1LevelHigh = (p1Level - p2Level) > 0;
        boolean isP1DefeatP2 = (p1Attack - p2Defence) > 0;
        boolean isP2DefeatP1 = (p2Attack - p1Defence) > 0;

        System.out.println(p1.getName() + " VS " + p2.getName());

        if(isP1LevelHigh) {
            System.out.println("A");
            System.out.println(p1.getName() + "勝利！" + "因為" + p1.getName() + "等級高");
        } else if (isP2DefeatP1) {
            System.out.println(p2.getName() + "勝利！" + "因為" + p2.getName() + "的攻擊力" + p2.getAttack() + "，高於" + p1.getName() + "的防禦力" + p1.getDefence());
        } else if (isP1DefeatP2) {
            System.out.println(p1.getName() + "勝利！" + "因為" + p1.getName() + "的攻擊力" + p1.getAttack() + "，高於" + p2.getName() + "的防禦力" + p2.getDefence());
        } else {
            System.out.println("C，佛說有緣者");
            int temp = (int)(Math.random()*10)%2;
            System.out.println(temp == 0? p1.getName() + "勝利！": p2.getName() + "勝利！");
        }
    }
}
