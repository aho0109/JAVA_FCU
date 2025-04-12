package com.lee.self_practice.object_basic.b03_extends.textbook_practice;

public class School {
    public static void main(String[] args) {
        Role teacherA = new Teacher("石油王", 1990, "拉希德");
        System.out.println(teacherA.getInfo());

        Role student = new Student("花瓜", 1999, 5021, 2);
        System.out.println(student.getInfo());
    }
}

class Role {
    private String role;
    private String name;
    private int year;
    Role(String n, int y) {
        this.name = n;
        this.year = y;
    }
    public String getInfo() {
        return "【姓名】" + name + "\t【出生年】" + year;
    }
}

class Student extends Role {
    private final String role = "STUDENT";
    private int id;
    private int grade;

    Student(String n, int y, int id, int g) {
        super(n, y);
        this.id = id;
        this.grade = g;
    }
    @Override
    public String getInfo() {
        return super.getInfo() + "\t【學號】" + id + "\t【年級】" + grade;
    }
}

class Teacher extends Role{
    private final String role = "TEACHTER";
    private String subject;
    Teacher(String n, int y, String sub) {
        super(n, y);
        this.subject = sub;
    }
    @Override
    public String getInfo() {
        return super.getInfo() + "\t【授課科目】" + subject;
    }
}

//class SchoolUtility {
//    Role showInfoByName(String... str) {
//
//        return
//    }
//}



