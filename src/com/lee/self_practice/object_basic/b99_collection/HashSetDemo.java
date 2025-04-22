package com.lee.self_practice.object_basic.b99_collection;

import java.util.Collection;
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        Person p01 = new Person(40, "石油王");
        Person p02 = new Person(30, "Kakeru");

        System.out.println(p01.hashCode());
        System.out.println(p02.hashCode());
        System.out.println(p01.equals(p02));

        HashSet set01 = new HashSet();
        set01.add(p01);

        HashSet set02 = new HashSet();
        set02.add(p01);

        System.out.println(set01.hashCode());
        System.out.println(set02.hashCode());
        System.out.println(set01.toString());
        System.out.println(set02.toString());
        System.out.println(set01.equals(set02));
    }
}

class Person {
    int age;
    String name;
    Person() {}
    Person(int i, String s) {
        this.age = i;
        this.name = s;
    }
}
