
abstract class Attendancee {

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendancee {
    double login, logout, breakTime;

    OfficeAttendance(double login, double logout, double breakTime) {
        this.login = login;
        this.logout = logout;
        this.breakTime = breakTime;
    }

    double calculateWorkingHours() {
        return logout - login - breakTime;
    }
}

class RemoteAttendance extends Attendancee {
    double morningHours, eveningHours;

    RemoteAttendance(double morningHours, double eveningHours) {
        this.morningHours = morningHours;
        this.eveningHours = eveningHours;
    }

    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

class Attendence {
    public static void main(String[] args) {
        Attendancee a = new OfficeAttendance(9, 18, 1);
        Attendancee b = new RemoteAttendance(4, 5);

        a.displayAttendance();
        b.displayAttendance();
    }
}
