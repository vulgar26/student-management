package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Studentmanager manager = new Studentmanager();

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.next();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.next();
                    manager.addStudentToDB(new Student(name, age, studentId));
                    break;
                case 2:
                    System.out.print("Enter student ID to remove: ");
                    String studentIdToRemove = scanner.next();
                    manager.removeStudentFromDB(studentIdToRemove);
                    break;
                case 3:
                    manager.printAllStudentsFromDB();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}

