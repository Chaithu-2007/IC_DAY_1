package JAVA;

import java.util.*;

public class ExamRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<Integer> students = new HashSet<>();

        while (true) {

            System.out.println("\n1.Register Student");
            System.out.println("2.Check Registration");
            System.out.println("3.Cancel Registration");
            System.out.println("4.Display Total Participants");
            System.out.println("5.Display All Participants");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (students.add(id)) {
                        System.out.println("Registration Successful");
                    } else {
                        System.out.println("Student Already Registered");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    if (students.contains(id)) {
                        System.out.println("Student Registered");
                    } else {
                        System.out.println("Student Not Registered");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    if (students.remove(id)) {
                        System.out.println("Registration Cancelled");
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Total Participants: " + students.size());
                    break;

                case 5:
                    System.out.println("Registered Students:");
                    for (int s : students) {
                        System.out.println(s);
                    }
                    break;

                case 6:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

