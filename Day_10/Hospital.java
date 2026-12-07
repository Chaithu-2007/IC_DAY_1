
import java.util.ArrayList;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int patientId;

    Patient(String name, int age, int patientId) {
        super(name, age);
        this.patientId = patientId;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date;
    double fee;

    Appointment(Doctor doctor, Patient patient, String date, double fee) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.fee = fee;
    }

    void display() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Patient: " + patient.name);
        System.out.println("Date: " + date);
        System.out.println("Fee: " + fee);
    }
}

class Hospital {
    ArrayList<String> slots = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();

    void bookAppointment(Doctor d, Patient p, String date, double fee) {
        if (!slots.contains(d.name + date)) {
            slots.add(d.name + date);
            appointments.add(new Appointment(d, p, date, fee));
            System.out.println("Appointment booked");
        } else {
            System.out.println("Slot unavailable");
        }
    }

    public static void main(String[] args) {
        Hospital h = new Hospital();
        Doctor d = new Doctor("Ravi", 40, "Cardiology");
        Patient p = new Patient("Anil", 22, 101);

        h.bookAppointment(d, p, "2026-12-10", 500);
        h.bookAppointment(d, p, "2026-12-10", 500);

        for (Appointment a : h.appointments) {
            a.display();
        }
    }
}
