package com.example.employeems;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Save Data to File");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Select Type:");
                    System.out.println("1. Full-Time");
                    System.out.println("2. Part-Time");
                    int type = scanner.nextInt();

                    Employee emp;
                    if (type == 1) {
                        emp = new FullTimeEmployee(id, name, salary);
                    } else {
                        emp = new PartTimeEmployee(id, name, salary);
                    }

                    manager.addEmployee(emp);
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n---- Employee List ----");
                    if (manager.getEmployees().isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        manager.getEmployees().forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String keyword = scanner.nextLine();
                    var results = manager.search(keyword);

                    if (results.isEmpty()) {
                        System.out.println("No matching employee found.");
                    } else {
                        results.forEach(System.out::println);
                    }
                    break;

                case 4:
                    try {
                        manager.saveToFile("employees.txt");
                        System.out.println("Data saved to employees.txt");
                    } catch (IOException e) {
                        System.out.println("Error writing file: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}
