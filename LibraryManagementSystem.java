/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementsystem;

/**
 *
 * @author HP
 */

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private String studentId;
    private String password;

    public Student(String name, String studentId, String password) {
        this.name = name;
        this.studentId = studentId;
        this.password = password;
    }

    public String getStudentId() { return studentId; }
    public String getPassword() { return password; }
    public String getName() { return name; }
}

public class LibraryManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Library System (Java From Scratch) ---");
            System.out.println("1. Register Student");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Select choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: register(); break;
                case 2: login(); break;
                case 3: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void register() {
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Password: ");
        String pass = scanner.nextLine();

        students.add(new Student(name, id, pass));
        System.out.println("[Success] Student registered successfully.");
    }

    private static void login() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equals(id) && s.getPassword().equals(pass)) {
                System.out.println("[Welcome] Login successful! Hello, " + s.getName());
                return;
            }
        }
        System.out.println("[Error] Invalid ID or Password.");
    }
}

