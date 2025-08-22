package com.attendance;

public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private int year;

    public Student(int id, String name, String email, String course, int year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.year = year;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + course + ", Year " + year + ")";
    }
}
