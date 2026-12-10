// Program 5: Multithreading in Banking Application
// Simulates concurrent monthly interest calculation (Thread) and transaction report generation (Runnable).

import java.util.Scanner;

// Task 1: Calculate monthly interest (extends Thread)
class InterestCalculation extends Thread {
    double[] balances;
    double rate;

    InterestCalculation(double[] balances, double rate) {
        this.balances = balances;
        this.rate = rate;
    }

    public void run() {
        System.out.println("Calculating monthly interest...");
        for (double balance : balances) {
            double interest = balance * (rate / 12);
            System.out.println("Balance: " + balance + " | Monthly Interest: " + interest);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// Task 2: Generate transaction reports (implements Runnable)
class TransactionReport implements Runnable {
    String[] reports;

    TransactionReport(String[] reports) {
        this.reports = reports;
    }

    public void run() {
        System.out.println("Generating transaction reports...");
        for (String report : reports) {
            System.out.println("Report Entry: " + report);
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class BankingMultithreading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input interest rate
        System.out.print("Enter annual interest rate (e.g., 0.05 for 5%): ");
        double rate = sc.nextDouble();

        // Input number of accounts
        System.out.print("Enter number of customer accounts: ");
        int n = sc.nextInt();
        double[] balances = new double[n];

        // Input balances
        for (int i = 0; i < n; i++) {
            System.out.print("Enter balance for account " + (i + 1) + ": ");
            balances[i] = sc.nextDouble();
        }

        sc.nextLine(); // consume newline

        // Input number of transactions
        System.out.print("Enter number of transactions: ");
        int t = sc.nextInt();
        sc.nextLine(); // consume newline
        String[] reports = new String[t];

        // Input transaction details
        for (int i = 0; i < t; i++) {
            System.out.print("Enter transaction " + (i + 1) + ": ");
            reports[i] = sc.nextLine();
        }

        // Create threads
        InterestCalculation interestTask = new InterestCalculation(balances, rate);
        Thread reportTask = new Thread(new TransactionReport(reports));

        // Start threads concurrently
        interestTask.start();
        reportTask.start();

        System.out.println("Banking system tasks running concurrently...");
        sc.close();
    }
}
