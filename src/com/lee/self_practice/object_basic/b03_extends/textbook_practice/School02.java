package com.lee.self_practice.object_basic.b03_extends.textbook_practice;

public class School02 {
    public static void main(String[] args) {


    }
}

class Role02 {
    private String role;
    private String name;
    private int year;
    Role02(String n, int y) {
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

class Student02 extends Role {
    private final String role = "STUDENT";
    private int id;
    private int grade;

    Student02(String n, int y, int id, int g) {
        super(n, y);
        this.id = id;
        this.grade = g;
    }
    @Override
    public String getInfo() {
        return super.getInfo() + "\t【學號】" + id + "\t【年級】" + grade;
    }
}

class Teacher02 extends Role{
    private final String role = "TEACHTER";
    private String subject;
    Teacher02(String n, int y, String sub) {
        super(n, y);
        this.subject = sub;
    }
    @Override
    public String getInfo() {
        return super.getInfo() + "\t【授課科目】" + subject;
    }
}

class SchoolUtility02 {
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



