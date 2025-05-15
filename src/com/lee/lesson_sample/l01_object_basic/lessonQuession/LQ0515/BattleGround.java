package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0515;

// 設狀態，true者可以攻擊

public class BattleGround {
    public static void main(String[] args) {
        Psyduck psyduck00 = new Psyduck("薑母鴨");
        System.out.println(psyduck00.toString());
//        psyduck00.addCandy(20);psyduck00.increaseAttack();psyduck00.increaseDefence();psyduck00.levelUp();

        Pikachu pikachu00 = new Pikachu("賴皮秋");
        System.out.println(pikachu00.toString());
//        pikachu00.addCandy(20);pikachu00.increaseAttack();pikachu00.increaseDefence();pikachu00.levelUp();

        Turtle turtle00 = new Turtle("消防車");
        System.out.println(turtle00.toString());
//        turtle00.addCandy(20);turtle00.increaseAttack();turtle00.increaseDefence();turtle00.levelUp();
        System.out.println("===========");

        // 只有一次攻防
        fightV01(pikachu00, turtle00);
        System.out.println("===========");

        // 至死方休
        Psyduck psyduck02 = new Psyduck("北京烤鴨", 6);
        Turtle turtle02 = new Turtle("龜甲萬", 10);
        System.out.println(psyduck02);
        System.out.println(turtle02);
        fightV02(psyduck02, turtle02);



    }

    static void fightV01(Pokemon pA, Pokemon pB) {
        // 決定誰先攻擊，方便以下邏輯撰寫，不用再修正
        int tempAttackFirst = (int)(Math.random()*10)%2;
        // 決定誰是p1 p2 方便以下邏輯不需再變更
        Pokemon p1 = (tempAttackFirst == 0)? pA: pB;
        Pokemon p2 = (tempAttackFirst != 0)? pA: pB;

        System.out.println(p1.getName() + " VS " + p2.getName());
        
        int p1Level = p1.getLevel();
        int p2Level = p2.getLevel();
        int p1Attack = p1.getAttack();
        int p2Attack = p2.getAttack();
        int p1Defence = p1.getDefence();
        int p2Defence = p2.getDefence();
        boolean isEven = (p1Level == p2Level);
        boolean isP1LevelHigh = (p1Level > p2Level);
        boolean isP2LevelHigh = (p1Level < p2Level);
        boolean isP1DefeatP2 = (p1Attack > p2Defence);
        boolean isP2DefeatP1 = (p2Attack > p1Defence);

        if (isEven) {
            if (p1Attack == p2Defence) {
                System.out.println("C，佛說有緣者");
                int temp = (int)(Math.random()*10)%2;
                System.out.println(temp == 0? p1.getName() + "勝利！": p2.getName() + "勝利！");
            } else if (isP1DefeatP2) {
                System.out.println(p1.getName() + "勝利！" + "因為" + p1.getName() + "的攻擊力" + p1.getAttack() + "，高於" + p2.getName() + "的防禦力" + p2.getDefence());
            } else if (isP2DefeatP1){
                System.out.println(p1.getName() + "攻擊力太低了！" + p2.getName() + "反擊！");
                System.out.println(p2.getName() + "勝利！" + "因為" + p2.getName() + "的攻擊力" + p2.getAttack() + "，高於" + p1.getName() + "的防禦力" + p1.getDefence());
            } else {
                System.out.println("誰都打不贏誰！平手！");
            }
        } else {
            System.out.println(isP1LevelHigh? p1.getName() + "勝利！" + "因為" + p1.getName() + "等級高"
                                            : p2.getName() + "勝利！" + "因為" + p2.getName() + "等級高");
        }

    }

    // 還沒好ＱＱ
    static void fightV02(Pokemon pA, Pokemon pB) {
        // 決定誰先攻擊，方便以下邏輯撰寫，不用再修正誰p1誰p2
        int tempAttackFirst = (int)(Math.random()*10)%2;
        // 用來存最原始參考，不放進回圈，不然會無法預期
        Pokemon attacker = (tempAttackFirst == 0)? pA: pB;
        Pokemon defender = (tempAttackFirst != 0)? pA: pB;

        System.out.println(attacker.getName() + " VS " + defender.getName());

        int wave = 1;
        boolean draw = false;

        // 給回圈用的參考暫時存放
        Pokemon p1 = attacker;
        Pokemon p2 = defender;

        while (attacker.getLife() > 0 & defender.getLife() > 0) {
            int p1Level = p1.getLevel();
            int p2Level = p2.getLevel();
            int p1Attack = p1.getAttack();
            int p2Attack = p2.getAttack();
            int p1Defence = p1.getDefence();
            int p2Defence = p2.getDefence();
            boolean isEven = (p1Level == p2Level);
            boolean isP1LevelHigh = (p1Level > p2Level);
            boolean isP2LevelHigh = (p1Level < p2Level);
            boolean isP1DefeatP2 = (p1Attack > p2Defence);
            boolean isP2DefeatP1 = (p2Attack > p1Defence);

            System.out.println("第" + wave + "局");
            if (isEven) {
                if (p1Attack == p2Defence) { // p1無法突破p2
                    if (isP2DefeatP1) { // 如果p2可以突破p1，就進下一回合
                        continue;
                    } else { // 如果p2也無法突破p1，強制結束
                        draw = true;
                        break;
                    }
                } else if (isP1DefeatP2) {
                    // p2破防，p2減血
                    p2.setLife(p2.getLife() - (p1Attack-p2Defence));
                    p1.showCurrentStatus();
                    p2.showCurrentStatus();
                } else if (isP2DefeatP1){
                    System.out.println(p1.getName() + "攻擊力太低了！" + p2.getName() + "反擊！");
                    // p1破防，p1減血
                    p1.setLife(p1.getLife() - (p2Attack-p1Defence));
                    p1.showCurrentStatus();
                    p2.showCurrentStatus();
                }
            } else {
                System.out.println(isP1LevelHigh? p1.getName() + "直接勝利！" + "因為" + p1.getName() + "等級高"
                        : p2.getName() + "直接勝利！" + "因為" + p2.getName() + "等級高");
            }
            // 攻守互換
            Pokemon temp = p1;
            p1 = p2;
            p2 = temp;

            wave++;
            System.out.println("==================================");
        }

        //boolean isAttackerDead = (attacker.getLife() < 0); 還是不行ＱＱ
        boolean isPaDead = pA.getLife() < 0;

        if (draw) {
            System.out.println("不是針對誰，我是說在座的各位 都 是 拉 基");
        } else {
            System.out.println(isPaDead ? pB.getName() + "獲勝！": pA.getName() + "獲勝！");
        }


    }

    // 先放的先攻擊，邏輯較簡單
    static void fightV03(Pokemon pA, Pokemon pB) {

        System.out.println(pA.getName() + " VS " + pB.getName());

        int wave = 1;
        boolean draw = false;

        // 給回圈用的參考暫時存放
        Pokemon p1 = pA;
        Pokemon p2 = pB;

        while (pA.getLife() > 0 & pB.getLife() > 0) {
            int p1Level = p1.getLevel();
            int p2Level = p2.getLevel();
            int p1Attack = p1.getAttack();
            int p2Attack = p2.getAttack();
            int p1Defence = p1.getDefence();
            int p2Defence = p2.getDefence();
            boolean isEven = (p1Level == p2Level);
            boolean isP1LevelHigh = (p1Level > p2Level);
            boolean isP2LevelHigh = (p1Level < p2Level);
            boolean isP1DefeatP2 = (p1Attack > p2Defence);
            boolean isP2DefeatP1 = (p2Attack > p1Defence);

            System.out.println("第" + wave + "局");
            if (isEven) {
                if (p1Attack == p2Defence) { // p1無法突破p2
                    if (isP2DefeatP1) { // 如果p2可以突破p1，就進下一回合
                        continue;
                    } else { // 如果p2也無法突破p1，強制結束
                        draw = true;
                        break;
                    }
                } else if (isP1DefeatP2) {
                    // p2破防，p2減血
                    p2.setLife(p2.getLife() - (p1Attack-p2Defence));
                    p1.showCurrentStatus();
                    p2.showCurrentStatus();
                } else if (isP2DefeatP1){
                    System.out.println(p1.getName() + "攻擊力太低了！" + p2.getName() + "反擊！");
                    // p1破防，p1減血
                    p1.setLife(p1.getLife() - (p2Attack-p1Defence));
                    p1.showCurrentStatus();
                    p2.showCurrentStatus();
                }
            } else {
                System.out.println(isP1LevelHigh? p1.getName() + "直接勝利！" + "因為" + p1.getName() + "等級高"
                        : p2.getName() + "直接勝利！" + "因為" + p2.getName() + "等級高");
            }
            // 攻守互換
            Pokemon temp = p1;
            p1 = p2;
            p2 = temp;

            wave++;
            System.out.println("==================================");
        }

        //boolean isAttackerDead = (attacker.getLife() < 0); 還是不行ＱＱ
        boolean isPaDead = (pA.getLife() < 0);

        if (draw) {
            System.out.println("不是針對誰，我是說在座的各位 都 是 拉 基");
        } else {
            System.out.println(isPaDead ? pB.getName() + "獲勝！": pA.getName() + "獲勝！");
        }


    }
}
