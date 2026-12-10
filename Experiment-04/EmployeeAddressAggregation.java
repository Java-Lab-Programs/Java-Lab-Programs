// Program 4: Object Relationships and Inter-Class Communication
// Demonstrates aggregation where multiple Employee objects share a single Address object.

import java.util.Scanner;

class Address {
    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    void displayAddress() {
        System.out.println(city + ", " + state);
    }
}

class Employee {
    int id;
    String name;
    Address address; // reference to Address object

    Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    void displayEmployee() {
        System.out.print("Employee ID: " + id + ", Name: " + name + ", Address: ");
        address.displayAddress();
    }
}

public class EmployeeAddressAggregation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read common address details
        System.out.print("Enter city: ");
        String city = sc.nextLine();
        System.out.print("Enter state: ");
        String state = sc.nextLine();
        Address addr = new Address(city, state);

        // Read number of employees
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee[] employees = new Employee[n];

        // Read employee details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            employees[i] = new Employee(id, name, addr);
        }

        // Display employee details
        System.out.println("\n--- Employee Details ---");
        for (Employee e : employees) {
            e.displayEmployee();
        }

        sc.close();
    }
}
