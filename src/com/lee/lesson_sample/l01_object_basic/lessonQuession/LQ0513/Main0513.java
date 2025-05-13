package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0513;

public class Main0513 {
    public static void main(String[] args) {
        Animal dog01 = new Dog();
        Animal cat01 = new Cat();
        Animal cow01 = new Cow();
        Toy toy01 = new Toy();
        toy01.pressButtom(dog01);
        toy01.pressButtom(cat01);
        toy01.pressButtom(cow01);
    }
}
