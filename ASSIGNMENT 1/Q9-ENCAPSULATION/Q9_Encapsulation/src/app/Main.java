package app;

import model.Patient;
import model.Doctor;
import service.AppointmentService;

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient("P901", "Divya", 62);
        Doctor d = new Doctor("D901", 400);
        AppointmentService service = new AppointmentService();

        System.out.println("Patient: " + p.getName() + ", age " + p.getAge());
        System.out.println("Doctor fee: Rs." + d.getFee());
        System.out.println("First booking: " + service.book(d.getDoctorId(), "2026-12-30", "10:00"));
        System.out.println("Conflicting booking: " + service.book(d.getDoctorId(), "2026-12-30", "10:00"));

        try { p.setAge(-5); }
        catch (IllegalArgumentException e) { System.out.println("Validation: " + e.getMessage()); }
        try { d.setFee(-100); }
        catch (IllegalArgumentException e) { System.out.println("Validation: " + e.getMessage()); }
    }
}
