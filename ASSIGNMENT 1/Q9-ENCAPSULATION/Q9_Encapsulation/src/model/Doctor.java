package model;

public class Doctor {
    private final String doctorId;
    private double fee;

    public Doctor(String doctorId, double fee) {
        if (doctorId == null || doctorId.isBlank())
            throw new IllegalArgumentException("Doctor ID cannot be blank");
        this.doctorId = doctorId;
        setFee(fee);
    }
    public String getDoctorId() { return doctorId; }
    public double getFee() { return fee; }
    public void setFee(double fee) {
        if (fee < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.fee = fee;
    }
}
