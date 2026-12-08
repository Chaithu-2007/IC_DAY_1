package JAVA;

import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "Name: " + name + " Salary: " + salary;
    }
}

public class EmployeeSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Employee> employees = new HashMap<>();

        while (true) {

            System.out.println("\n1.Add Employee");
            System.out.println("2.Search Employee");
            System.out.println("3.Update Salary");
            System.out.println("4.Remove Employee");
            System.out.println("5.Display Employees Above 50000");
            System.out.println("6.Display All Employees");
            System.out.println("7.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID Already Exists");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employees.put(id, new Employee(name, salary));
                    System.out.println("Employee Added");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id)) {
                        System.out.println(employees.get(id));
                    } else {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.containsKey(id)) {
                        System.out.print("Enter New Salary: ");
                        employees.get(id).salary = sc.nextDouble();
                        System.out.println("Salary Updated");
                    } else {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();

                    if (employees.remove(id) != null) {
                        System.out.println("Employee Removed");
                    } else {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 5:
                    for (Map.Entry<Integer, Employee> e : employees.entrySet()) {
                        if (e.getValue().salary > 50000) {
                            System.out.println("ID: " + e.getKey() + " " + e.getValue());
                        }
                    }
                    break;

                case 6:
                    for (Map.Entry<Integer, Employee> e : employees.entrySet()) {
                        System.out.println("ID: " + e.getKey() + " " + e.getValue());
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