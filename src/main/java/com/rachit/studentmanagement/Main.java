package com.rachit.studentmanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();

        boolean running = true;

        System.out.println("================================");
        System.out.println("     Student Management System");
        System.out.println("================================");

        while (running) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("\nChoose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    studentService.addStudent(scanner);
                    break;

                case 2:
                    studentService.showStudents();
                    break;

                case 3:
                    studentService.updateStudent(scanner);
                    break;

                case 4:
                    studentService.deleteStudent(scanner);
                    break;

                case 5:
                    running = false;
                    System.out.println("\nExiting Student Management System...");
                    break;

                default:
                    System.out.println("\nInvalid option. Please choose between 1 and 5.");
            }
        }

        scanner.close();
    }
}