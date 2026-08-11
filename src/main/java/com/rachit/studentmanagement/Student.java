package com.rachit.studentmanagement;

    // This class stores the details of a student.

public class Student {

    private int id;
    private String name;
    private int age;
    private String course;
    private String email;

    // Constructor to create a student object with the given details

    public Student(int id, String name, int age, String course, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getCourse() {
        return course;
    }
    public String getEmail() {
        return email;
    }

    // Setters are used to update student details

    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // Used to display student details in a readable format

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Course: " + course +
                ", Email: " + email;
    }
}
