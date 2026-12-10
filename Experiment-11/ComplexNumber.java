// Program 11: ComplexNumber - constructors, this keyword, overloading
public class ComplexNumber {
    double real, imag;

    ComplexNumber() {
        this(0, 0); // default
    }

    ComplexNumber(double real, double imag) { // parameterized
        this.real = real;
        this.imag = imag;
    }

    ComplexNumber(ComplexNumber c) {
        this(c.real, c.imag); // copy
    }

    ComplexNumber add(ComplexNumber c) {
        return new ComplexNumber(this.real + c.real, this.imag + c.imag);
    }

    ComplexNumber add(double r) {
        return new ComplexNumber(this.real + r, this.imag);
    }

    ComplexNumber multiply(ComplexNumber c) {
        return new ComplexNumber(
                real * c.real - imag * c.imag,
                real * c.imag + imag * c.real
        );
    }

    ComplexNumber multiply(double k) {
        return new ComplexNumber(real * k, imag * k);
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    public static void main(String[] args) {
        ComplexNumber c1 = new ComplexNumber();
        ComplexNumber c2 = new ComplexNumber(3, 4);
        ComplexNumber c3 = new ComplexNumber(c2);

        System.out.print("Default c1: ");
        c1.display();
        System.out.print("Param   c2: ");
        c2.display();
        System.out.print("Copy    c3: ");
        c3.display();

        System.out.print("c2 + c3   : ");
        c2.add(c3).display();
        System.out.print("c2 + 5    : ");
        c2.add(5).display();
        System.out.print("c2 * c3   : ");
        c2.multiply(c3).display();
        System.out.print("c2 * 2    : ");
        c2.multiply(2).display();

        ComplexNumber ref = c2; // two references, same object
        ref.real = 10;
        System.out.print("After ref.real=10, c2: ");
        c2.display();
        System.out.println("ref == c2 ? " + (ref == c2));
        System.out.println("c3 == c2 ? " + (c3 == c2) + " (copy is a separate object)");
    }
}
