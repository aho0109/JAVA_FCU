package com.lee.self_practice.object_basic.b05_innerClass;

public class innerClass01 {

    public static void main(String[] args) {
        Outside outside = new Outside(1);
        outside.outFunction();
        outside.callInFunction();

        Outside.Inside inside01 = outside.new Inside(9);
        inside01.inFunction();
        inside01.callOutFunction();

        Outside.Inside inside02 = new Outside(2).new Inside(99);
        inside02.inFunction();
        inside02.callOutFunction();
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