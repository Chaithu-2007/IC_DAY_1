package JAVA;
import java.util.*;

public class StudentMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> students = new HashMap<>();

        while (true) {

            System.out.println("\n1.Add Student Marks");
            System.out.println("2.Update Marks");
            System.out.println("3.Search Marks");
            System.out.println("4.Find Highest Marks");
            System.out.println("5.Calculate Average");
            System.out.println("6.Display Passed Students");
            System.out.println("7.Display All Students");
            System.out.println("8.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    if (students.containsKey(name)) {
                        System.out.println("Student Already Exists");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    students.put(name, marks);
                    System.out.println("Marks Added");
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    name = sc.next();

                    if (students.containsKey(name)) {
                        System.out.print("Enter New Marks: ");
                        students.put(name, sc.nextInt());
                        System.out.println("Marks Updated");
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    name = sc.next();

                    if (students.containsKey(name)) {
                        System.out.println("Marks: " + students.get(name));
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records");
                        break;
                    }

                    String topper = "";
                    int highest = -1;

                    for (Map.Entry<String, Integer> e : students.entrySet()) {
                        if (e.getValue() > highest) {
                            highest = e.getValue();
                            topper = e.getKey();
                        }
                    }

                    System.out.println("Topper: " + topper);
                    System.out.println("Highest Marks: " + highest);
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records");
                        break;
                    }

                    int total = 0;

                    for (int m : students.values()) {
                        total += m;
                    }

                    double average = (double) total / students.size();

                    System.out.println("Average Marks: " + average);
                    break;

                case 6:
                    System.out.println("Passed Students:");

                    for (Map.Entry<String, Integer> e : students.entrySet()) {
                        if (e.getValue() >= 40) {
                            System.out.println(e.getKey() + " " + e.getValue());
                        }
                    }
                    break;

                case 7:
                    for (Map.Entry<String, Integer> e : students.entrySet()) {
                        System.out.println(e.getKey() + " " + e.getValue());
                    }
                    break;

                case 8:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

