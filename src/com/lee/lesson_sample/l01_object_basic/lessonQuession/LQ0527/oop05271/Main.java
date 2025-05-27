package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05271;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    MainBoard asusBoard = new AsusMainBoard();

    IntelCpu i3Cpu = new I3Cpu();
    asusBoard.installCpu(i3Cpu);
    asusBoard.calculate();

    IntelCpu i9Cpu = new I9Cpu();
    asusBoard.installCpu(i9Cpu);
    asusBoard.calculate();

    GigaMainBoard gigaBoard = new GigaMainBoard();
    I5Cpu i5Cpu = new I5Cpu();
    gigaBoard.installCpu(i5Cpu);
    gigaBoard.calculate();

  }
}