package com.rachit.studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    // Takes student details from the user and keeps them in the list
    public void addStudent(Scanner scanner) {

        System.out.println("\n--- Add New Student ---");

        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Course: ");
        String course = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        Student newStudent = new Student(id, name, age, course, email);
        students.add(newStudent);

        System.out.println("Student added.");
    }

    // Prints the students currently stored in the application
    public void showStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records available.");
            return;
        }

        System.out.println("\n--- Students ---");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void updateStudent(Scanner scanner) {

        System.out.print("\nEnter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student studentToUpdate = findStudentById(id);

        if (studentToUpdate == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("New name: ");
        studentToUpdate.setName(scanner.nextLine());

        System.out.print("New age: ");
        studentToUpdate.setAge(scanner.nextInt());
        scanner.nextLine();

        System.out.print("New course: ");
        studentToUpdate.setCourse(scanner.nextLine());

        System.out.print("New email: ");
        studentToUpdate.setEmail(scanner.nextLine());

        System.out.println("Student details updated.");
    }

    public void deleteStudent(Scanner scanner) {

        System.out.print("\nEnter Student ID to delete: ");
        int id = scanner.nextInt();

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("Student removed.");
    }

    // Keeps the ID search in one place instead of repeating the same loop
    private Student findStudentById(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }
}