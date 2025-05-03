package com.lee.self_practice.s01_object_basic.b03_extends;

// (看00)建立子類別的物件(實例)時，JAVA會自動呼叫父類別的空建構子
// (看01)因此，子類別可以只初始化自己的成員變數，繼承而來的變數交由父類別的空建構子初始化
public class ExtendsDemoMS00 {
    public static void main(String[] args) {
        GM gm = new GM();System.out.println("==================================");
        Gundam gundam = new Gundam();System.out.println("==================================");
        FreedoomGundam freedoomGundam = new FreedoomGundam();System.out.println("==================================");
    }
}

class GM {
    String weapon = "光束軍刀";
    GM() {
        System.out.println("我是吉姆我有" + weapon);
    }
}

class Gundam extends GM {
    //String weapon = "超絕光束軍刀";
    String weapon02 = "光束步槍";
    Gundam() {
        System.out.println("我是鋼彈我有" + weapon + "，" + weapon02);
    }
}

class FreedoomGundam extends Gundam {
    //String weapon = "電漿光束軍刀";
    //String weapon02 = "狼式光束步槍";
    String weapon03 = "浮游砲";
    FreedoomGundam() {
        System.out.println("我是自由我有" + weapon + "，" + weapon02 + "，" + weapon03);
    }
}