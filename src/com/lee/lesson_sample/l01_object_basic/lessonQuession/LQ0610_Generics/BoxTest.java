package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0610_Generics;

public class BoxTest {
    public static void main(String[] args) {

    }
}

// 沒正確使用到泛型
class SuperMapBox01<K, V> {
    // private int a1; 可知這裡寫的K是變數名稱，不是型別
    private Object K;
    private Object V;

    public void setK(Object k) {
        K = k;
    }
    public void setV(Object v) {
        V = v;
    }
    public Object getK() {
        return K;
    }
    public Object getV() {
        return V;
    }
}

// 正確寫法
class SuperMapBox02<K, V> {

    private K Object1;
    private V Object2;

    public void setObject1(K object1) {
        Object1 = object1;
    }

    public void setObject2(V object2) {
        Object2 = object2;
    }

    public K getObject1() {
        return Object1;
    }

    public V getObject2() {
        return Object2;
    }
}