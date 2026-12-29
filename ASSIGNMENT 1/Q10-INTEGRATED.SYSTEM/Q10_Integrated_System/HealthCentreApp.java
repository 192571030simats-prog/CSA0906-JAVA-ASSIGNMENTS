import java.util.*;

class Patient {
    private final String id, name, category;
    private final int age;
    Patient(String id, String name, int age, String category) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("ID and name are required");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.id = id; this.name = name; this.age = age; this.category = category;
    }
    String getId() { return id; }
    String getName() { return name; }
    int getAge() { return age; }
    String getCategory() { return category; }
    int priority() {
        if (category.equalsIgnoreCase("Emergency")) return 1;
        if (age >= 60) return 2;
        if (category.equalsIgnoreCase("Appointment")) return 3;
        return 4;
    }
}
class Doctor {
    private final String id, name, specialization;
    private final double fee;
    Doctor(String id, String name, String specialization, double fee) {
        if (fee < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.id=id; this.name=name; this.specialization=specialization; this.fee=fee;
    }
    String getId() { return id; }
    String getName() { return name; }
    String getSpecialization() { return specialization; }
    double getFee() { return fee; }
}
class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final String date, time, mode;
    Appointment(Patient p, Doctor d, String date, String time, String mode) {
        patient=p; doctor=d; this.date=date; this.time=time; this.mode=mode;
    }
    Patient getPatient() { return patient; }
    Doctor getDoctor() { return doctor; }
    String getDate() { return date; }
    String getTime() { return time; }
    String getMode() { return mode; }
}
class Bill {
    private final double amount;
    Bill(double amount) { if (amount < 0) throw new IllegalArgumentException(); this.amount=amount; }
    void print() { System.out.printf(Locale.US, "Final bill: Rs.%.2f%n", amount); }
}
public class HealthCentreApp {
    private static int nextToken = 1;
    private static final Set<String> booked = new HashSet<>();
    private static final List<Patient> queue = new ArrayList<>();

    static int register(Patient p) {
        queue.add(p);
        return nextToken++;
    }
    static boolean allocate(Appointment a) {
        String key = a.getDoctor().getId()+"|"+a.getDate()+"|"+a.getTime();
        return booked.add(key);
    }
    static Patient nextPatient() {
        if (queue.isEmpty()) return null;
        queue.sort(Comparator.comparingInt(Patient::priority));
        return queue.remove(0);
    }
    static Bill createBill(Appointment a, boolean subsidyEligible) {
        double fee = a.getDoctor().getFee();
        if (a.getMode().equalsIgnoreCase("Tele")) fee += 50;
        if (subsidyEligible) fee *= 0.80; // 20% subsidy
        return new Bill(fee);
    }
    public static void main(String[] args) {
        Doctor doctor = new Doctor("D01", "Dr. Meena", "General Medicine", 500);

        Patient walkIn = new Patient("P01", "Arun", 25, "WalkIn");
        Patient senior = new Patient("P02", "Bala", 67, "WalkIn");
        Patient emergency = new Patient("P03", "Chitra", 40, "Emergency");

        System.out.println("REGISTERED PATIENTS");
        System.out.println(walkIn.getName()+" token "+register(walkIn));
        System.out.println(senior.getName()+" token "+register(senior));
        System.out.println(emergency.getName()+" token "+register(emergency));

        Appointment appointment = new Appointment(senior, doctor, "2026-12-30", "10:00", "Tele");
        System.out.println("Appointment allocated: "+allocate(appointment));
        System.out.println("Conflicting slot allocated: "+allocate(appointment));

        System.out.println("QUEUE ORDER");
        Patient p;
        while ((p = nextPatient()) != null)
            System.out.println(p.getName()+" (priority "+p.priority()+")");

        System.out.println("BILL");
        System.out.println("Patient: "+appointment.getPatient().getName());
        System.out.println("Consultation mode: "+appointment.getMode());
        System.out.println("Base fee: Rs."+doctor.getFee());
        System.out.println("Tele-consultation charge: Rs.50");
        System.out.println("Subsidy: 20%");
        createBill(appointment, true).print();

        System.out.println("Daily summary: 3 patients registered; 1 appointment booked.");
    }
}
