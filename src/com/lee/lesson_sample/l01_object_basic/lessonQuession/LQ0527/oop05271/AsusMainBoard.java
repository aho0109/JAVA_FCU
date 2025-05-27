package com.lee.lesson_sample.l01_object_basic.lessonQuession.LQ0527.oop05271;

public class AsusMainBoard implements MainBoard{

  private IntelCpu cpu;

  @Override
  public void installCpu(IntelCpu cpu) {
    this.cpu = cpu;
  }

  @Override
  public void installRam() {

  }

  @Override
  public void installVga() {

  }

  @Override
  public void calculate() {
    if (cpu != null) {
      System.out.println("Asusboard is calculating....");
      cpu.pin1();
      cpu.pin107();
    }
  }
}
