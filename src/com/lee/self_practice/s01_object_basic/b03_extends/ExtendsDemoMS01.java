package com.lee.self_practice.s01_object_basic.b03_extends;

// (看00)建立子類別的物件(實例)時，JAVA會自動呼叫父類別的空建構子
// (看01)因此，子類別可以只初始化自己的成員變數，繼承而來的變數交由父類別的空建構子初始化
public class ExtendsDemoMS01 {
    public static void main(String[] args) {
        GM01 gm = new GM01("光束軍刀");System.out.println("==================================");
        Gundam01 gundam = new Gundam01("光束軍刀", "光束步槍");System.out.println("==================================");
        FreedoomGundam01 freedoomGundam = new FreedoomGundam01("光束軍刀", "光束步槍", "浮游砲");System.out.println("==================================");
    }
}

class GM01 {
    String weaponA;
    GM01(String wA) {
        this.weaponA = wA;
        System.out.println("我是吉姆我有" + weaponA);
    }
}

class Gundam01 extends GM01 {
    String weaponB;
    Gundam01(String wA, String wB) {
        super(wA);
        this.weaponB = wB;
        System.out.println("我是鋼彈我有" + wA + "，" + weaponB);
    }
}

class FreedoomGundam01 extends Gundam01 {
    String weaponC;
    FreedoomGundam01(String wA, String wB, String wC) {
        super(wA, wB);
        this.weaponC = wC;
        System.out.println("我是自由我有" + wA + "，" + wB + "，" + weaponC);
    }
}