package com.example.alihamza.model;

import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private String rollNumber;
    private String department;
    private String phoneNumber;
    private String email;
    private String imagePath;

    public Student(String name, String rollNumber, String department, String phoneNumber, String email) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.imagePath = null;
    }

    public Student(String name, String rollNumber, String department, String phoneNumber, String email, String imagePath) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.imagePath = imagePath;
    }

    public Student(int id, String name, String rollNumber, String department, String phoneNumber, String email, String imagePath) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.imagePath = imagePath;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}