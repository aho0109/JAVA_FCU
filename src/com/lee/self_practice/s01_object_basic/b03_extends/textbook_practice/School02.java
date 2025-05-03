package com.lee.self_practice.s01_object_basic.b03_extends.textbook_practice;

public class School02 {
    public static void main(String[] args) {
        Role teacherA = new Teacher("石油王", 1990, "拉希德");
        System.out.println(teacherA.getInfo());
        Role teacherB = new Teacher("德古拉", 1995, "將軍");
        System.out.println(teacherB.getInfo());

        Role studentA = new Student("花瓜", 1999, 5021, 2);
        System.out.println(studentA.getInfo());
        Role studentB = new Student("沙哭啦拉", 2001, 5022, 1);
        System.out.println(studentB.getInfo());

        SchoolUtility02 schoolUtility02 = new SchoolUtility02();
        Role[] rolesArr01 = schoolUtility02.showInfoByName01(teacherA, studentA, teacherB, studentB);
        System.out.println("單純輸出");
        for (Role r: rolesArr01) {
            System.out.println(r.getInfo());
        }

        System.out.println("姓名排序輸出");
        Role[] rolesByName = schoolUtility02.showInfoByName02(teacherA, studentA, teacherB, studentB);
        for (Role r: rolesByName) {
            System.out.println(r.getInfo());
        }
        System.out.println("年齡排序輸出");
        Role[] rolesByAge = schoolUtility02.showInfoByAge(teacherA, studentA, teacherB, studentB);
        for (Role r: rolesByAge) {
            System.out.println(r.getInfo());
        }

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
        CompareByName compare = new CompareByName();
        compare.compare(roles);
        return roles;
    }
    // 依據年齡排序
    Role[] showInfoByAge(Role... roles) {
        CompareByAge compare = new CompareByAge();
        compare.compare(roles);
        return roles;
    }
}

class Compararor {
    void compare(Role...roles) {
    }
}

class CompareByName extends Compararor {
    void compare(Role...roles) {
        for (int i = 0; i < roles.length-1; i++) {
            for (int j = 0 ; j < roles.length-1-i; j++) {
                if (roles[j].getName().compareTo(roles[j+1].getName()) > 0 ) {
                    Role temp = roles[j];
                    roles[j] = roles[j+1];
                    roles[j+1] = temp;
                }
            }
        }
    }
}

class CompareByAge extends Compararor {
    void compare(Role...roles) {
        for (int i = 0; i < roles.length-1; i++) {
            for (int j = 0 ; j < roles.length-1-i; j++) {
                if (roles[j].getYear() > (roles[j+1].getYear())) {
                    Role temp = roles[j];
                    roles[j] = roles[j+1];
                    roles[j+1] = temp;
                }
            }
        }
    }
}


