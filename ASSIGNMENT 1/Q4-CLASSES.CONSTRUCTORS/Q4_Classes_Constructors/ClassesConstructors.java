class Patient {
    private String id, name;
    private int age;

    Patient(String id, String name) { this(id, name, 0); }
    Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Invalid ID");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.id = id; this.name = name; this.age = age;
    }
    String getName() { return name; }
    int getAge() { return age; }
}
class Doctor {
    String id, name;
    Doctor(String id, String name) { this.id = id; this.name = name; }
}
class Appointment {
    Patient patient;
    Doctor doctor;
    String date, time;
    Appointment(Patient patient, Doctor doctor, String date, String time) {
        this.patient = patient; this.doctor = doctor;
        this.date = date; this.time = time;
    }
    void display() {
        System.out.println(patient.getName() + " has appointment with " + doctor.name);
        System.out.println(date + " at " + time);
    }
}
class Bill {
    double amount;
    Bill(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative bill");
        this.amount = amount;
    }
    void print() { System.out.println("Bill: Rs." + amount); }
}
public class ClassesConstructors {
    public static void main(String[] args) {
        Patient p = new Patient("P201", "Kavya", 34);
        Doctor d = new Doctor("D01", "Dr. Anand");
        Appointment a = new Appointment(p, d, "30-12-2026", "11:00 AM");
        a.display();
        new Bill(450).print();
    }
}
