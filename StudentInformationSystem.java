/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentinformationsystem;
import java.util.ArrayList;
import java.util.Scanner;


class Student {
    String name, section;
    int grade;

    Student(String name, int grade, String section) {
        this.name = name;
        this.grade = grade;
        this.section = section;
    }

    public String toString() {
        return name + " | Grade " + grade + " | Section: " + section;
    }
}
/**
 *
 * @author rayra
 */
public class StudentInformationSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> System.exit(0);
                default -> System.out.println("Invalid Option!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Grade: ");
        int grade = sc.nextInt();
        sc.nextLine();
        System.out.print("Section: ");
        String sec = sc.nextLine();

        students.add(new Student(name, grade, sec));
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        System.out.println("\n=== STUDENT LIST ===");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    static void searchStudent() {
        System.out.print("Enter student name: ");
        String search = sc.nextLine();

        for (Student s : students) {
            if (s.name.equalsIgnoreCase(search)) {
                System.out.println("FOUND: " + s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    static void updateStudent() {
        viewStudents();
        System.out.print("Enter number to update: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index < 0 || index >= students.size()) {
            System.out.println("Invalid selection!");
            return;
        }

        System.out.print("New Name: ");
        students.get(index).name = sc.nextLine();
        System.out.print("New Grade: ");
        students.get(index).grade = sc.nextInt();
        sc.nextLine();
        System.out.print("New Section: ");
        students.get(index).section = sc.nextLine();

        System.out.println("Student Updated!");
    }

    static void deleteStudent() {
        viewStudents();
        System.out.print("Enter number to delete: ");
        int index = sc.nextInt() - 1;

        if (index < 0 || index >= students.size()) {
            System.out.println("Invalid selection!");
            return;
        }

        students.remove(index);
        System.out.println("Student Deleted!");
    }
}