package com.lee.self_practice.s01_object_basic.b05_innerClass;

// 匿名內部類別
// 行為上可細分
// 匿名類別（發生 繼承B類別）
// 匿名內部類別（發生 A的內部類別 + 繼承繼承B類別）
public class AnonymousClass00 {

    // 匿名類別（發生 繼承B類別）
    public static void main(String[] args) {
        // 第一種寫法
        AnnTest anonClass = new AnnTest() {
            int anInt = 555;
            String anStr = "匿名類別，同時發生繼承";
            @Override
            public String toString() {
                return anStr + anInt + ATInt;
            }
        }; // 這裡要加****;****
        // 匿名類別是表達式形式定義的，所以結尾以分號;來結束
        System.out.println(anonClass.toString());


        // 第二種寫法，當場寫當場用
        new AnnTest(){
            int anInt = 666;
            String anStr = "匿名類別，當場寫方法當場用";

            public void print666() {
                System.out.println(anStr + anInt + ATInt + super.ATInt);
            }
        }.print666();

        AnnOut annOut = new AnnOut(1925, "我是AnnOut");
        annOut.bothInnerAndAnonymous();
    }
}

// 匿名內部類別（發生 A的內部類別 + 繼承繼承B類別）
class AnnOut {
    int outInt;
    String str;

    AnnOut() {}

    AnnOut(int i, String s) {
        this.outInt = i;
        this.str = s;
    }

    void printAnn() {
        System.out.println(str + outInt);
    }

    // 演示
    void bothInnerAndAnonymous() {
        // 第二種寫法，當場寫當場用
        // 因為寫在方法內，所以也是區域內部類別
        // 故に、匿名區域內部類別
        new AnnTest(){
            int anInt = 666;
            String anStr = "匿名類別，當場寫方法當場用";

            public void print666() {
                System.out.println(anStr + anInt);
                System.out.println("這是繼承來的:" + ATInt);
                System.out.println("這是內部類別來的:" + outInt);
            }
        }.print666();
    }

    // 待研究
    AnnTest anonClass = new AnnTest() {
        int anInt = 555;
        String anStr = "匿名類別，同時發生繼承";
        @Override
        public String toString() {
            return anStr + anInt;
        }
    };

}

class AnnTest {
    int ATInt = 2020;
}


// 匿名內部類 建構子
