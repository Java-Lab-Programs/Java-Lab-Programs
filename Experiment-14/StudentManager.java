// Program 14: Student records using ArrayList and Iterator
import java.util.ArrayList;
import java.util.Iterator;

class Student {
    String usn, name;
    double cgpa;

    Student(String usn, String name, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.cgpa = cgpa;
    }

    public String toString() {
        return usn + "  " + name + "  CGPA: " + cgpa;
    }
}

public class StudentManager {
    static ArrayList<Student> list = new ArrayList<>();

    static void insert(Student s) {
        list.add(s);
        System.out.println("Inserted: " + s);
    }

    static Student search(String usn) {
        for (Student s : list) { // enhanced for-loop
            if (s.usn.equalsIgnoreCase(usn)) {
                return s;
            }
        }
        return null;
    }

    static void updateCgpa(String usn, double cgpa) {
        Student s = search(usn);
        if (s != null) {
            s.cgpa = cgpa;
            System.out.println("Updated: " + s);
        } else {
            System.out.println("USN " + usn + " not found");
        }
    }

    static void remove(String usn) {
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().usn.equalsIgnoreCase(usn)) {
                it.remove();
                System.out.println("Removed USN: " + usn);
                return;
            }
        }
        System.out.println("USN " + usn + " not found");
    }

    static void displayAll() {
        System.out.println("--- All Students ---");
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void main(String[] args) {
        insert(new Student("1DS24IS001", "Arjun", 8.5));
        insert(new Student("1DS24IS002", "Priya", 9.1));
        insert(new Student("1DS24IS003", "Rahul", 7.8));
        displayAll();

        Student s = search("1DS24IS002");
        System.out.println("Search result: " + (s != null ? s : "Not found"));

        updateCgpa("1DS24IS003", 8.2);
        remove("1DS24IS001");
        displayAll();
    }
}
