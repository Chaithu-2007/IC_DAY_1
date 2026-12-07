
import java.util.ArrayList;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Project {
    String projectName;
    int duration;
    String status;
    ArrayList<Employee> members = new ArrayList<>();

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    void addEmployee(Employee e) {
        for (Employee emp : members) {
            if (emp.id == e.id) {
                System.out.println("Employee already allocated");
                return;
            }
        }
        members.add(e);
        System.out.println(e.name + " allocated");
    }
}

class Team extends Project {
    Team(String name, int duration, String status) {
        super(name, duration, status);
    }
}

class ProjectManager extends Employee {
    ProjectManager(int id, String name) {
        super(id, name);
    }

    void displayProject(Project p) {
        System.out.println("Manager: " + name);
        System.out.println("Project: " + p.projectName);
        System.out.println("Duration: " + p.duration);
        System.out.println("Status: " + p.status);

        for (Employee e : p.members) {
            System.out.println(e.id + " " + e.name);
        }
    }
}

class ProjectAllocation {
    public static void main(String[] args) {
        Team t = new Team("Banking System", 6, "Active");

        Employee e1 = new Employee(1, "Anil");
        Employee e2 = new Employee(2, "Bhavana");

        ProjectManager pm = new ProjectManager(10, "Rahul");

        t.addEmployee(e1);
        t.addEmployee(e2);
        t.addEmployee(e1);

        pm.displayProject(t);
    }
}
