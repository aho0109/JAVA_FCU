package com.lee.self_practice.s01_object_basic.b01_method;

import java.util.Arrays;

public class M00_CallByRef {
    // 為何要加static???
    static People01 p1 = new People01();
    static Poeple02 p2 = new Poeple02();

    public static void main(String[] args) {
        int a = p1.age;
        int b = p2.age;
        System.out.println("傳值呼叫");
        System.out.println("原本P1和P2的年齡是" + a +" " + b);
        changeAge(a, b);
        System.out.println("後來P1和P2的年齡是" + a +" " + b);

        String[] strA = p1.hobby;
        String[] strB = p2.hobby;
        System.out.println(strA);
        System.out.println(strA[1]);
        System.out.println("傳參呼叫");
        System.out.println("原本P1的興趣是" + Arrays.toString(strA));
        System.out.println("原本P2的興趣是" + Arrays.toString(strB));

        changeHobby(strA, strB);
        System.out.println("後來P1的興趣是" + Arrays.toString(strA));
        System.out.println("後來P2的興趣是" + Arrays.toString(strB));

        changeHobby01(strA, strB);
        System.out.println("後來P1的興趣是" + Arrays.toString(strA));
        System.out.println("後來P2的興趣是" + Arrays.toString(strB));

        changeHobby02(strA, strB);
        System.out.println("再度後來P1的興趣是" + Arrays.toString(strA));
        System.out.println("再度後來P2的興趣是" + Arrays.toString(strB));

    }

    static void changeAge(int x, int y) {
        int t = x;
        x = y;
        y = t;
    }


    static void changeHobby(String[] x, String[] y) {
        x = y;
        // 這裡只是把strA、strB的參考地址複製給x y，
        // x y確實指向strA、strB，
        // 但x y是只存在於此的區域變數，沒有return出去，就不會影響到strA、strB
    }

    static String[] changeHobby01(String[] x, String[] y) {
        x = y;
        return x;
        // 上面要配合改寫成 strA = changeHobby01(strA, strB);
        // strA 的指向就被替換了
    }

    static void changeHobby02(String[] x, String[] y) {
        for (int i = 0; i < x.length && i < y.length; i++) {
            x[i] = y[i];
        }
        // 看下方筆記吧哈哈，一言難盡啦
    }
}

class People01 {
    int age = 25;
    String name = "Willium";
    String[] hobby = new String[]{"riding", "sleeping", "drawing"};
}

class  Poeple02 {
    int age = 23;
    String name = "Mai";
    String[] hobby = new String[]{"嘿", "呀", "呼"};
}

/*
strA、strA[i]都是參考地址，既然同樣是參考地址
x和y是區域變數，那為何x[i]、y[i]就不是呢

--前者--
原本：
x → strA
現在：
x → strB（但 strA 根本沒改）

--後者--
沒有改 x 本身的參考地址，而是：
透過 x 這個參考（指向 strA 陣列）進去那個陣列物件本身，然後改了裡面的東西
這就像是：
x 是鑰匙，開的是 strA 陣列的門
x[0] = y[0] 是你走進去 strA 裡，把第 0 格的東西換掉
➡️ strA 本體的內容就真的被改到了
 */