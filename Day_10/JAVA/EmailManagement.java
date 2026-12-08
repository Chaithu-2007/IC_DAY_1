package JAVA;
import java.util.*;

public class EmailManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<String> emails = new HashSet<>();

        while (true) {

            System.out.println("\n1.Add Email");
            System.out.println("2.Search Email");
            System.out.println("3.Remove Email");
            System.out.println("4.Display Emails");
            System.out.println("5.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    if (emails.add(email)) {
                        System.out.println("Email Added");
                    } else {
                        System.out.println("Email Already Exists");
                    }
                    break;

                case 2:
                    System.out.print("Enter Email: ");
                    email = sc.next();

                    if (emails.contains(email)) {
                        System.out.println("Email Found");
                    } else {
                        System.out.println("Email Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Email: ");
                    email = sc.next();

                    if (emails.remove(email)) {
                        System.out.println("Email Removed");
                    } else {
                        System.out.println("Email Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Unique Emails:");
                    for (String e : emails) {
                        System.out.println(e);
                    }
                    break;

                case 5:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
