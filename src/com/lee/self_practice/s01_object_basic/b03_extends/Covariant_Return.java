package com.lee.self_practice.s01_object_basic.b03_extends;

// 協變回傳 Covariance
// 子類別複寫父類別方法時，若父方法的回傳資料型別是xx類別
// 子類方法可改成傳回""xx類別的子類別""
public class Covariant_Return {
    public static void main(String[] args) {
        Daughter daughter = new Daughter();
        daughter.scream();

        Son son = new Son();
        son.scream();

        //BadSon badSon = new BadSon();
        //badSon.sceam();
        //System.out.println(badSon.sceam());

        Mother mother = new Mother();
        //mother.whisper(); // 回傳是Father物件，沒動作要再進一步如下
        mother.whisper().scream();
        Sister sister = new Sister();
        //sister.whisper(); // 回傳是Son物件，沒動作要再進一步如下
        sister.whisper().scream();
    }
}

class Father {
    Father scream() {
        System.out.println("我是你爸");
        return new Father();
    }
}

class Daughter extends Father {
    @Override
    Father scream() {
        System.out.println("乖女兒");
        return new Father();
    }
}

class Son extends Father {
    @Override
    Son scream() {
        System.out.println("龜兒子");
        return new Son();
    }
}

//// 不行，要回傳有繼承關係的子類別才行
//class BadSon extends Father {
//    String scream() {
//        System.out.println("超級龜兒子");
//        return "八加九";
//    }
//}


class Mother {
    Father whisper() {
        return new Father();
    }
}

class Sister extends Mother {
    @Override
    Son whisper() {
        return new Son();
    }
}
