import java.time.LocalDate;
import java.time.LocalTime;

public class DataTypes {
    public static void main(String[] args) {
        String patientId = "P102";
        int age = 67;
        LocalDate appointmentDate = LocalDate.of(2026, 12, 30);
        LocalTime appointmentTime = LocalTime.of(10, 30);
        int tokenNumber = 12;
        long feeInPaise = 25000L; // Rs.250.00, avoids decimal rounding
        boolean paymentStatus = false; // false = pending

        String[][] doctors = {
            {"D01", "Dr. Meena", "Cardiology"},
            {"D02", "Dr. Ravi", "General Medicine"}
        };
        String[][][] slots = {
            {{"09:00", "Available"}, {"10:00", "Booked"}},
            {{"09:30", "Available"}, {"11:00", "Available"}}
        };
        String[][] waitingLists = {
            {"P102", "P105"},
            {"P103"}
        };

        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Patient ID cannot be blank");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Invalid age");
        if (feeInPaise < 0)
            throw new IllegalArgumentException("Fee cannot be negative");

        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment: " + appointmentDate + " " + appointmentTime);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Fee: Rs." + (feeInPaise / 100.0));
        System.out.println("Payment: " + (paymentStatus ? "Paid" : "Pending"));
        System.out.println("Doctors stored: " + doctors.length);
        System.out.println("Doctor 1, slot 2: " + slots[0][1][0] + " - " + slots[0][1][1]);
        System.out.println("First waiting patient: " + waitingLists[0][0]);
    }
}
