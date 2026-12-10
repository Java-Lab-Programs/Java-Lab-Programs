// Program 3: Default Values and Class Design
// Demonstrates instance variables, static variables, constructors, and object arrays using an Employee class.

import java.util.Scanner;

class Employee {
    // Instance variables
    int id;
    String name;
    double salary;

    // Static variable shared across all employees
    static String company = "TechCorp";

    // Constructor
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details
    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: RS" + salary);
        System.out.println("Company: " + company);
        System.out.println("---------------------------");
    }
}

public class EmployeeClassDesign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of employees
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee[] employees = new Employee[n];

        // Input employee details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline

            employees[i] = new Employee(id, name, salary);
        }

        // Display all employee details
        System.out.println("\nEmployee Details:");
        for (Employee e : employees) {
            e.displayDetails();
        }

        // Access static variable
        System.out.println("Company (static): " + Employee.company);

        sc.close();
    }
}
