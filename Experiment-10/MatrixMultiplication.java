// Program 10: Matrix Multiplication Operations
// Multiplies student marks matrix with subject weightages matrix to compute weighted scores.

import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read dimensions of first matrix (marks)
        System.out.print("Enter number of students (rows): ");
        int m = sc.nextInt();
        System.out.print("Enter number of subjects (columns): ");
        int n = sc.nextInt();

        int[][] marks = new int[m][n];
        System.out.println("\nEnter marks of " + m + " students in " + n + " subjects:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Student " + (i + 1) + ", Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        // Read dimensions of second matrix (weightages)
        System.out.print("\nEnter number of subjects (rows) for weightage matrix: ");
        int p = sc.nextInt();
        System.out.print("Enter number of weightage categories (columns): ");
        int q = sc.nextInt();

        if (n != p) {
            System.out.println("Matrix multiplication not possible! Columns of marks must equal rows of weightages.");
            sc.close();
            return;
        }

        int[][] weightages = new int[p][q];
        System.out.println("\nEnter subject weightages:");
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < q; j++) {
                System.out.print("Subject " + (i + 1) + ", Weightage " + (j + 1) + ": ");
                weightages[i][j] = sc.nextInt();
            }
        }

        // Resultant matrix
        int[][] result = new int[m][q];

        // Matrix multiplication
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < q; j++) {
                result[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    result[i][j] += marks[i][k] * weightages[k][j];
                }
            }
        }

        // Display results
        System.out.println("\nWeighted Scores (Resultant Matrix):");
        for (int i = 0; i < m; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            for (int j = 0; j < q; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
