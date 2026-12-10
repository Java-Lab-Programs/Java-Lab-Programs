// Program 8: Searching Operations on Arrays
// Demonstrates Linear Search and Binary Search on an array of student details using switch-case.

import java.util.Arrays;
import java.util.Scanner;

class SearchStudent {
    int rollNo;
    String name;
    int age;
    String branch;
    int semester;

    // Constructor
    SearchStudent(int rollNo, String name, int age, String branch, int semester) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.branch = branch;
        this.semester = semester;
    }

    // Display student details
    void displayDetails(int position) {
        System.out.println("Found at position: " + position);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Branch: " + branch);
        System.out.println("Semester: " + semester);
    }
}

public class StudentArraySearching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        SearchStudent[] students = new SearchStudent[n];

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1) + ":");
            System.out.print("Roll No: ");
            int rollNo = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Branch: ");
            String branch = sc.nextLine();

            System.out.print("Semester: ");
            int semester = sc.nextInt();

            students[i] = new SearchStudent(rollNo, name, age, branch, semester);
        }

        // Ask for roll number to search
        System.out.print("\nEnter roll number to search: ");
        int key = sc.nextInt();

        // Choose search method
        System.out.println("Choose search method:");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                // Linear Search
                boolean foundLinear = false;
                for (int i = 0; i < students.length; i++) {
                    if (students[i].rollNo == key) {
                        students[i].displayDetails(i + 1);
                        foundLinear = true;
                        break;
                    }
                }
                if (!foundLinear) {
                    System.out.println("Roll number " + key + " not found using Linear Search.");
                }
                break;

            case 2:
                // Binary Search (requires sorted array by rollNo)
                Arrays.sort(students, (a, b) -> Integer.compare(a.rollNo, b.rollNo));
                int low = 0;
                int high = students.length - 1;
                boolean foundBinary = false;

                while (low <= high) {
                    int mid = (low + high) / 2;
                    if (students[mid].rollNo == key) {
                        students[mid].displayDetails(mid + 1);
                        foundBinary = true;
                        break;
                    } else if (students[mid].rollNo < key) {
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }

                if (!foundBinary) {
                    System.out.println("Roll number " + key + " not found using Binary Search.");
                }
                break;

            default:
                System.out.println("Invalid choice! Please select 1 or 2.");
        }

        sc.close();
    }
}
