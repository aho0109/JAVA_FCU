package com.lee.self_practice.s01_object_basic.b05_innerClass;

public class innerClass01 {

    public static void main(String[] args) {
        Outside outside000 = new Outside(1);
        outside000.outFunction();
        outside000.callInFunction();

        // 常規建構01，產生多少個Inside物件，
        // 每個Inside物件都會內含outside000的指向資訊
        Outside.Inside inside01 = outside000.new Inside(9);
        inside01.inFunction();
        inside01.callOutFunction();

        // 常規建構02，產生多少個Inside物件，
        // 每個Inside物件都會內含“各自對應的Outside(2)物件”指向資訊
        // 看起Outside(2)物件像是用完即丟，
        // 但實際上因為有參考，當 inside02 沒有參考時，兩個才會一起被回收
        Outside.Inside inside02 = new Outside(2).new Inside(99);
        inside02.inFunction();
        inside02.callOutFunction();

        // 內外都是當場用當場丟
        new Outside(3).new Inside(666).inFunction();
        new Outside(4).new Inside(666).callOutFunction();
    }

}

class Outside {
    int id;
    String outStr = "外部字串";

    Outside(int i) {
        this.id = i;
    }

    void outFunction() {
        System.out.print("【外" + id + "】");
        System.out.println("外部方法");
    }

    void callInFunction() {
        System.out.print("【外" + id + "】");
        System.out.print("這裡是外部方法，呼叫___");
        //inFunction(); 內部類還沒實例，無法使用

        Inside inside = new Inside(1);
        inside.inFunction();
    }



    class Inside {
        int id;
        String inStr = "內部字串";

        Inside(int i) {
            this.id = i;
        }

        void inFunction() {
            System.out.print("【內" + id + "】");
            System.out.println("內部方法");
        }

        void callOutFunction() {
            System.out.print("【內" + id + "】");
            System.out.print("這裡是內部方法，呼叫___");
            outFunction();
        }
    }

}