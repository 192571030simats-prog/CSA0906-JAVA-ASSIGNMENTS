class Patient {
    protected String name;
    protected int age;
    Patient(String name, int age) {
        this.name = name; this.age = age;
        System.out.println("Patient constructor called");
    }
    int calculatePriority() { return 3; }
}
class WalkInPatient extends Patient {
    WalkInPatient(String name, int age) { super(name, age); }
}
class AppointmentPatient extends Patient {
    AppointmentPatient(String name, int age) { super(name, age); }
    @Override int calculatePriority() { return 2; }
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String name, int age) { super(name, age); }
    @Override int calculatePriority() { return 1; }
}
public class InheritanceDemo {
    public static void main(String[] args) {
        Patient[] list = {
            new WalkInPatient("Arun", 25),
            new AppointmentPatient("Bala", 40),
            new EmergencyPatient("Chitra", 30)
        };
        for (Patient p : list)
            System.out.println(p.name + " priority = " + p.calculatePriority());
    }
}
