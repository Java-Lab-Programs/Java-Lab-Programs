// Program 7: String Operations in Library Management System
// Demonstrates string concatenation, comparison, case conversion, and substring extraction.

import java.util.Scanner;

public class LibraryStringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] titles = new String[n];
        String[] authors = new String[n];

        // Input book details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for book " + (i + 1) + ":");
            System.out.print("Book Title: ");
            titles[i] = sc.nextLine();
            System.out.print("Author Name: ");
            authors[i] = sc.nextLine();
        }

        // Combine author and title using concatenation
        System.out.println("\nCombined Book Details (Author + Title):");
        for (int i = 0; i < n; i++) {
            String combined = authors[i] + " - " + titles[i];
            System.out.println(combined);
        }

        // Search operation using equalsIgnoreCase() and compareToIgnoreCase()
        System.out.print("\nEnter a book title to search: ");
        String searchTitle = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (titles[i].equalsIgnoreCase(searchTitle)) {
                System.out.println("Book found using equalsIgnoreCase(): " + titles[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found using equalsIgnoreCase(). Trying compareTo()...");
            for (int i = 0; i < n; i++) {
                if (titles[i].compareToIgnoreCase(searchTitle) == 0) {
                    System.out.println("Book found using compareToIgnoreCase(): " + titles[i]);
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Book not found in the library.");
        }

        // Case conversion demonstration
        System.out.println("\nCase Conversion for Uniform Formatting:");
        for (int i = 0; i < n; i++) {
            System.out.println("Original: " + titles[i]);
            System.out.println("Uppercase: " + titles[i].toUpperCase());
            System.out.println("Lowercase: " + titles[i].toLowerCase());
        }

        // Substring extraction for indexing keywords
        System.out.println("\nKeyword Extraction (First 3 letters of title):");
        for (int i = 0; i < n; i++) {
            String keyword = titles[i].substring(0, Math.min(3, titles[i].length()));
            System.out.println("Book: " + titles[i] + " -> Keyword: " + keyword);
        }

        sc.close();
    }
}
