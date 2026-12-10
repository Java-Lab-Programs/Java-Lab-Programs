// Program 6: Interface Implementation with Resizable Rectangle
// Demonstrates creating and implementing a Resizable interface in a Rectangle class.

import java.util.Scanner;

// Define the interface
interface Resizable {
    void resizeWidth(int newWidth);                    // absolute resize
    void resizeHeight(int newHeight);                  // absolute resize
    void scale(double widthFactor, double heightFactor); // relative resize
}

// Rectangle class implementing Resizable
class Rectangle implements Resizable {
    private int width;
    private int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    // Implement interface methods
    public void resizeWidth(int newWidth) {
        this.width = newWidth;
        System.out.println("Width resized to: " + this.width);
    }

    public void resizeHeight(int newHeight) {
        this.height = newHeight;
        System.out.println("Height resized to: " + this.height);
    }

    public void scale(double widthFactor, double heightFactor) {
        this.width = (int) (this.width * widthFactor);
        this.height = (int) (this.height * heightFactor);
        System.out.println("Scaled dimensions -> Width: " + this.width + ", Height: " + this.height);
    }

    public void display() {
        System.out.println("Rectangle dimensions -> Width: " + width + ", Height: " + height);
    }
}

public class ResizableRectangleInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input initial dimensions
        System.out.print("Enter initial width: ");
        int w = sc.nextInt();
        System.out.print("Enter initial height: ");
        int h = sc.nextInt();

        Rectangle rect = new Rectangle(w, h);
        rect.display();

        // Absolute resize
        System.out.print("Enter new width: ");
        int newW = sc.nextInt();
        rect.resizeWidth(newW);

        System.out.print("Enter new height: ");
        int newH = sc.nextInt();
        rect.resizeHeight(newH);

        // Relative scaling
        System.out.print("Enter width scaling factor (e.g., 1.5): ");
        double wf = sc.nextDouble();
        System.out.print("Enter height scaling factor (e.g., 0.75): ");
        double hf = sc.nextDouble();
        rect.scale(wf, hf);

        // Final dimensions
        rect.display();

        sc.close();
    }
}
