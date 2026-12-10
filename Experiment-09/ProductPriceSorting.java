// Program 9: Sorting an Array of Product Prices
// Demonstrates Bubble Sort and Selection Sort to arrange products in ascending order of price.

import java.util.Scanner;

class Product {
    String category; // Book or Stationery
    String name;
    double price;

    Product(String category, String name, double price) {
        this.category = category;
        this.name = name;
        this.price = price;
    }

    void displayDetails(int position) {
        System.out.println("Position " + position + ": " + category + " - " + name + " - Rs. " + price);
    }
}

public class ProductPriceSorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of products
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Product[] products = new Product[n];

        // Input product details
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for product " + (i + 1) + ":");
            System.out.print("Category (Book/Stationery): ");
            String category = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine(); // consume newline

            products[i] = new Product(category, name, price);
        }

        // Choose sorting method
        System.out.println("\nChoose sorting method:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                bubbleSort(products);
                System.out.println("\nProducts sorted using Bubble Sort:");
                break;
            case 2:
                selectionSort(products);
                System.out.println("\nProducts sorted using Selection Sort:");
                break;
            default:
                System.out.println("Invalid choice! Please select 1 or 2.");
                sc.close();
                return;
        }

        // Display sorted products
        for (int i = 0; i < n; i++) {
            products[i].displayDetails(i + 1);
        }

        sc.close();
    }

    // Bubble Sort by price
    public static void bubbleSort(Product[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].price > arr[j + 1].price) {
                    Product temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort by price
    public static void selectionSort(Product[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].price < arr[minIndex].price) {
                    minIndex = j;
                }
            }
            Product temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}
