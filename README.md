# Java-Lab-Programs

A collection of complete, beginner-friendly Java programs from the **Object Oriented Programming with Java (1BIS302)** Laboratory Manual (Department of Information Science & Engineering, Dayananda Sagar College of Engineering, Academic Year 2026–27).

## Java Version Requirements

- **Java Development Kit (JDK):** Java 8 (JDK 1.8) or higher (recommended: JDK 17 LTS or JDK 21 LTS).
- Any standard IDE (VS Code, IntelliJ IDEA, Eclipse, NetBeans) or command-line terminal with `javac` and `java` configured.

## Experiments & Programs

| Experiment | Topic | Program File |
| :--- | :--- | :--- |
| **Experiment 01** | Java Environment Setup and Basic Loop Patterns | [`BasicLoopPatterns.java`](Experiment-01/BasicLoopPatterns.java) |
| **Experiment 02** | Advanced Pattern Generation with Nested Loops | [`AdvancedLoopPatterns.java`](Experiment-02/AdvancedLoopPatterns.java) |
| **Experiment 03** | Default Values and Class Design | [`EmployeeClassDesign.java`](Experiment-03/EmployeeClassDesign.java) |
| **Experiment 04** | Object Relationships and Inter-Class Communication | [`EmployeeAddressAggregation.java`](Experiment-04/EmployeeAddressAggregation.java) |
| **Experiment 05** | Multithreading in Banking Application | [`BankingMultithreading.java`](Experiment-05/BankingMultithreading.java) |
| **Experiment 06** | Interface Implementation with Resizable Rectangle | [`ResizableRectangleInterface.java`](Experiment-06/ResizableRectangleInterface.java) |
| **Experiment 07** | String Operations in Library Management System | [`LibraryStringOperations.java`](Experiment-07/LibraryStringOperations.java) |
| **Experiment 08** | Searching Operations on Arrays (Linear & Binary Search) | [`StudentArraySearching.java`](Experiment-08/StudentArraySearching.java) |
| **Experiment 09** | Sorting an Array of Product Prices (Bubble & Selection Sort) | [`ProductPriceSorting.java`](Experiment-09/ProductPriceSorting.java) |
| **Experiment 10** | Matrix Multiplication Operations | [`MatrixMultiplication.java`](Experiment-10/MatrixMultiplication.java) |
| **Experiment 11** | ComplexNumber Class (Constructors, `this`, Overloaded `add()` and `multiply()`) | [`ComplexNumber.java`](Experiment-11/ComplexNumber.java) |
| **Experiment 12** | Hospital Patients & Beds (Static Members, Recursion, Garbage Collection) | [`Hospital.java`](Experiment-12/Hospital.java) |
| **Experiment 13** | Digital Wallet with Custom `InsufficientFundsException` | [`InsufficientFundsException.java`](Experiment-13/InsufficientFundsException.java), [`DigitalWallet.java`](Experiment-13/DigitalWallet.java) |
| **Experiment 14** | Student Records using `ArrayList` and `Iterator` | [`StudentManager.java`](Experiment-14/StudentManager.java) |

### Detailed Program Breakdown

1. **Experiment-01**
   - `BasicLoopPatterns.java` — Prints a right-angled triangle, pyramid, and inverted triangle using nested `for` loops.
2. **Experiment-02**
   - `AdvancedLoopPatterns.java` — Prints a diamond pattern, hollow pyramid, and checkerboard grid using nested loops and conditional statements.
3. **Experiment-03**
   - `EmployeeClassDesign.java` — Demonstrates instance variables, static variables, constructors, and object arrays using an `Employee` class.
4. **Experiment-04**
   - `EmployeeAddressAggregation.java` — Demonstrates aggregation (`HAS-A` relationship) where multiple `Employee` objects share a common `Address` object.
5. **Experiment-05**
   - `BankingMultithreading.java` — Simulates concurrent monthly interest calculation (`Thread`) and transaction report generation (`Runnable`).
6. **Experiment-06**
   - `ResizableRectangleInterface.java` — Defines a `Resizable` interface (`resizeWidth`, `resizeHeight`, `scale`) and implements it in a `Rectangle` class.
7. **Experiment-07**
   - `LibraryStringOperations.java` — Performs string concatenation, search comparison (`equalsIgnoreCase`, `compareToIgnoreCase`), case conversion (`toUpperCase`, `toLowerCase`), and keyword extraction (`substring`).
8. **Experiment-08**
   - `StudentArraySearching.java` — Stores student records in an array and searches by roll number using Linear Search or Binary Search via `switch-case`.
9. **Experiment-09**
   - `ProductPriceSorting.java` — Sorts an array of products in ascending order of price using Bubble Sort or Selection Sort via `switch-case`.
10. **Experiment-10**
    - `MatrixMultiplication.java` — Multiplies a student marks matrix by a subject weightages matrix to compute weighted scores.
11. **Experiment-11**
    - `ComplexNumber.java` — Demonstrates default, parameterized, and copy constructors, `this` keyword, overloaded `add()` and `multiply()` methods, and object reference comparison.
12. **Experiment-12**
    - `Hospital.java` — Demonstrates static members (`totalPatients`, `availableBeds`), recursive billing calculation, and garbage collection (`finalize()`).
13. **Experiment-13**
    - `InsufficientFundsException.java` & `DigitalWallet.java` — Implements a custom checked exception and handles deposits/withdrawals with `try`/`catch`/`finally`.
14. **Experiment-14**
    - `StudentManager.java` — Manages student records (`insert`, `search`, `updateCgpa`, `remove`, `displayAll`) using `ArrayList` and `Iterator`.

## How to Compile and Run

1. Open a terminal/command prompt and navigate to the specific experiment folder, for example:
   ```bash
   cd Experiment-01
   ```
2. Compile the Java source file:
   ```bash
   javac BasicLoopPatterns.java
   ```
3. Run the compiled program:
   ```bash
   java BasicLoopPatterns
   ```

> **Note:** Replace `Experiment-01` and `BasicLoopPatterns` with the folder and class name of the experiment you want to run.
