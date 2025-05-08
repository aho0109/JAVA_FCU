package com.lee.lesson_sample.l01_object_basic.lessonQuession;

import java.util.Date;

public class Student {
    private String name;
    private int id;
    private String email;
    private String passwword;
    private String address;
    private Date date;

    public Student() {
    }

    public Student(String name, int id, String email, String passwword, String address, Date date) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.passwword = passwword;
        this.address = address;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswword() {
        return passwword;
    }

    public String getAddress() {
        return address;
    }

    public Date getDate() {
        return date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswword(String passwword) {
        this.passwword = passwword;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
