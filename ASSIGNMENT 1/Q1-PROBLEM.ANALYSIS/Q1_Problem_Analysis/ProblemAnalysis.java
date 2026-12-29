class Patient {
    String patientId, name;
    int age;
    void registerPatient() {
        System.out.println("Patient registered successfully");
    }
}
class Doctor {
    String doctorId, name, specialization;
    double consultationFee;
    void displayDoctor() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Fee: Rs." + consultationFee);
    }
}
class Appointment {
    int appointmentId;
    String date, time;
    void bookAppointment() {
        System.out.println("Appointment booked successfully");
    }
}
class Bill {
    double amount;
    String paymentStatus;
    void generateBill() {
        System.out.println("Bill Amount: Rs." + amount);
        System.out.println("Payment Status: " + paymentStatus);
    }
}
public class ProblemAnalysis {
    public static void main(String[] args) {
        Patient p = new Patient();
        p.patientId = "P101"; p.name = "Arun"; p.age = 25;
        p.registerPatient();

        Doctor d = new Doctor();
        d.doctorId = "D101"; d.name = "Dr. Kumar";
        d.specialization = "Cardiology"; d.consultationFee = 500;
        d.displayDoctor();

        Appointment a = new Appointment();
        a.appointmentId = 101; a.date = "29-12-2026"; a.time = "10:00 AM";
        a.bookAppointment();

        Bill b = new Bill();
        b.amount = 500; b.paymentStatus = "Paid";
        b.generateBill();
    }
}
