package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0515;

public abstract class Pokemon {
    private String name;
    private final String specie;
    private int candyNum;

    private int level;
    private int life;
    private int attack;
    private int defence;


    public Pokemon(String s) {
        this.name = s;
        this.specie = this.getClass().getSimpleName();
        this.candyNum = 50;

        this.level = (int) (Math.random()*10 + 1);
        this.level = 10; // 測試同等級
        this.life = 40;
        //this.attack = (int) (Math.random()*100);
        this.attack = 10; // 測試攻擊力相等
        //this.defence = (int) (Math.random()*100);
        this.defence = 5;
    }

    public Pokemon(String name, int attack) {
        this.name = name;
        this.specie = this.getClass().getSimpleName();
        this.candyNum = 50;

        this.level = 10;
        this.life = 40;
        this.attack = attack;
        this.defence = 5;

    }

    public String toString() {
        return "【名稱】" + this.name + "\t【種族】" + this.specie + "\t【糖果數量】" + this.candyNum + "\t【等級】" + this.level + "\t【生命值】" + this.life + "\t【攻擊力】" + this.attack +  "\t【防禦力】" + this.defence;
    }

    public void showCurrentStatus() {
        System.out.println("【名稱】" + this.name + "\t【生命值】" + this.life);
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

    public int getLife() {
        return life;
    }
    public void setLife(int life) {
        this.life = life;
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

