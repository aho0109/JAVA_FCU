package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0515;

public abstract class Pokemon {
    private String name;
    private final String specie;
    private int level;
    private int candyNum;
    private int attack;
    private int defence;


    public Pokemon(String s) {
        this.name = s;
        this.specie = this.getClass().getSimpleName();
        this.level = (int) (Math.random()*200);
        this.candyNum = 50;
        this.attack = (int) (Math.random()*2000);
        this.defence = (int) (Math.random()*1000);
    }

    public String toString() {
        return "【名稱】" + this.name + "【種族】" + this.specie + "【等級】" + this.level + "【糖果數量】" + this.candyNum + "【攻擊力】" + this.attack +  "【防禦力】" + this.defence;
    }

    public void addCandy(int i) {
        this.candyNum += i;
        System.out.println("糖果增加" + i + "!");
        System.out.println(this);
    }

    public void increaseAttack() {
        if (this.candyNum < 1) {
            System.out.println("candyNum not enough");
        } else {
            this.attack += 2;
            this.candyNum--;
        }
        System.out.println("攻擊提升!");
        System.out.println(this);
    }

    public void increaseDefence() {
        if (this.candyNum < 2) {
            System.out.println("candyNum not enough");
        } else {
            this.defence++;
            this.candyNum -= 2;
        }
        System.out.println("防禦提升!");
        System.out.println(this);
    }

    public void levelUp() {
        if (this.candyNum < 20) {
            System.out.println("candyNum not enough");
        } else {
            this.level ++;
            this.candyNum -= 20;
        }
        System.out.println("等級提升!");
        System.out.println(this);
    }

    public String getName() {
        return this.name;
    }

    public int getLevel() {
        return this.level;
    }

    public int getCandyNum() {
        return this.candyNum;
    }

    public int getAttack() {
        return this.attack;
    }

    public int getDefence() {
        return this.defence;
    }
}

