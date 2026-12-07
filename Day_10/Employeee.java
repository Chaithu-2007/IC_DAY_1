
class Employee {
    int id;
    String name, department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println(id + " " + name + " " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int hours;

    TeachingStaff(int id, String name, String department, String subject, int hours) {
        super(id, name, department);
        this.subject = subject;
        this.hours = hours;
    }

    void salary() {
        System.out.println("Teaching Salary: " + hours * 500);
    }

    void show() {
        display();
        System.out.println(subject + " " + hours);
        salary();
    }
}

class NonTeachingStaff extends Employee {
    String role;
    int hours;

    NonTeachingStaff(int id, String name, String department, String role, int hours) {
        super(id, name, department);
        this.role = role;
        this.hours = hours;
    }

    void salary() {
        System.out.println("Non-Teaching Salary: " + hours * 300);
    }

    void show() {
        display();
        System.out.println(role + " " + hours);
        salary();
    }
}

class Employeee {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(1, "Anil", "CSE", "Java", 100);
        NonTeachingStaff n = new NonTeachingStaff(2, "Ravi", "Admin", "Clerk", 100);

        t.show();
        n.show();
    }
}
