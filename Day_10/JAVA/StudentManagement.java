package JAVA;
import java.util.*;

class Student {
    int id;
    String name;
    String department;
    int marks;

    Student(int id, String name, String department, int marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + marks;
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n1.Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Marks");
            System.out.println("5.Delete Student");
            System.out.println("6.Students Above 80");
            System.out.println("7.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    students.add(new Student(id, name, dept, marks));
                    System.out.println("Student Added");
                    break;

                case 2:
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            System.out.println(s);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int updateId = sc.nextInt();

                    found = false;

                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextInt();
                            System.out.println("Marks Updated");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int deleteId = sc.nextInt();

                    found = false;

                    Iterator<Student> it = students.iterator();

                    while (it.hasNext()) {
                        Student s = it.next();

                        if (s.id == deleteId) {
                            it.remove();
                            found = true;
                            System.out.println("Student Deleted");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 6:
                    for (Student s : students) {
                        if (s.marks > 80) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 7:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
