package com.example.studentmanagement.model;

public class Student {
    private String id;
    private String name;
    private double gpa;

    public Student() {}
    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name != null ? name.trim() : null;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getRank() {
        if (gpa >= 9) return "Xuất sắc";
        else if (gpa >= 8) return "Giỏi";
        else if (gpa >= 6.5) return "Khá";
        else if (gpa >= 5) return "Trung bình";
        else return "Yếu";
    }
}