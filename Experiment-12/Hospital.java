// Program 12: Hospital - static members, recursion, garbage collection
class Patient {
    static int totalPatients = 0;
    static int availableBeds = 3;
    String name;

    Patient(String name) {
        this.name = name;
    }

    static boolean admit(Patient p) {
        if (availableBeds == 0) {
            System.out.println("No beds available for " + p.name);
            return false;
        }
        totalPatients++;
        availableBeds--;
        System.out.println(p.name + " admitted. Beds left: " + availableBeds);
        return true;
    }

    static void discharge(Patient p) {
        totalPatients--;
        availableBeds++;
        System.out.println(p.name + " discharged. Beds left: " + availableBeds);
    }

    // Recursive: total bill for 'days' days, then insurance discount applied
    static double bill(int days, double perDay) {
        if (days == 0) {
            return 0;
        }
        return perDay + bill(days - 1, perDay);
    }

    static double finalBill(int days, double perDay, double discountPct) {
        double total = bill(days, perDay);
        return total - total * discountPct / 100;
    }

    @Override
    protected void finalize() {
        System.out.println("Garbage collected: " + name);
    }
}

public class Hospital {
    public static void main(String[] args) throws InterruptedException {
        Patient p1 = new Patient("Ravi"), p2 = new Patient("Asha"),
                p3 = new Patient("Kiran"), p4 = new Patient("Meena");

        Patient.admit(p1);
        Patient.admit(p2);
        Patient.admit(p3);
        Patient.admit(p4);
        System.out.println("Total patients: " + Patient.totalPatients);

        System.out.println("Bill for Ravi (5 days, Rs.2000/day, 20% insurance): Rs."
                + Patient.finalBill(5, 2000, 20));
        Patient.discharge(p1);

        // Garbage collection demo
        Patient temp1 = new Patient("Temp1");
        Patient temp2 = new Patient("Temp2");
        temp1 = null;
        temp2 = null;
        System.gc();
        Thread.sleep(500);
        System.out.println("Requested garbage collection.");
    }
}
