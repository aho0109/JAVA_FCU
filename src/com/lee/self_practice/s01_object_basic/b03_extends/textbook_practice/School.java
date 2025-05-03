package com.lee.self_practice.s01_object_basic.b03_extends.textbook_practice;

public class School {
    public static void main(String[] args) {

        Role teacherA = new Teacher("石油王", 1990, "拉希德");
        System.out.println(teacherA.getInfo());
        Role teacherB = new Teacher("德古拉", 1995, "將軍");
        System.out.println(teacherB.getInfo());

        Role studentA = new Student("花瓜", 1999, 5021, 2);
        System.out.println(studentA.getInfo());
        Role studentB = new Student("沙哭啦拉", 2001, 5022, 1);
        System.out.println(studentB.getInfo());

        SchoolUtility schoolUtility = new SchoolUtility();
        Role[] rolesArr01 = schoolUtility.showInfoByName01(teacherA, studentA, teacherB, studentB);
        System.out.println("單純輸出");
        for (Role r: rolesArr01) {
            System.out.println(r.getInfo());
        }

//        int i = teacherB.getName().compareTo(teacherA.getName());
//        System.out.println(i);

        System.out.println("姓名排序輸出");
        Role[] rolesByName = schoolUtility.showInfoByName02(teacherA, studentA, teacherB, studentB);
        for (Role r: rolesByName) {
            System.out.println(r.getInfo());
        }
        System.out.println("年齡排序輸出");
        Role[] rolesByAge = schoolUtility.showInfoByAge(teacherA, studentA, teacherB, studentB);
        for (Role r: rolesByAge) {
            System.out.println(r.getInfo());
        }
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

    public String getName() {
        return name;
    }
    public int getYear() {
        return year;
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

class SchoolUtility {
    // 新增一個方法，傳入任意個學生和老師物件，並依據姓名排序後，顯示每個人的資訊
    // 傳入的是teacher、student
    Role[] showInfoByName01(Role... roles) {
        return roles;
    }

    // 依據姓名氣泡排序
    Role[] showInfoByName02(Role... roles) {
        for (int i = 0; i < roles.length-1; i++) {
            for (int j = 0 ; j < roles.length-1-i; j++) {
                if (roles[j].getName().compareTo(roles[j+1].getName()) > 0 ) {
                    Role temp = roles[j];
                    roles[j] = roles[j+1];
                    roles[j+1] = temp;
                }
            }
        }
        return roles;
    }

    // 依據年齡排序
    Role[] showInfoByAge(Role... roles) {
        for (int i = 0; i < roles.length-1; i++) {
            for (int j = 0 ; j < roles.length-1-i; j++) {
                if (roles[j].getYear() > (roles[j+1].getYear())) {
                    Role temp = roles[j];
                    roles[j] = roles[j+1];
                    roles[j+1] = temp;
                }
            }
        }
        return roles;
    }
}



