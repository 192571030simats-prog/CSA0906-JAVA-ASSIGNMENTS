package model;

public class Patient {
    private final String patientId;
    private String name;
    private int age;

    public Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Patient ID cannot be blank");
        this.patientId = patientId;
        setName(name);
        setAge(age);
    }
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be blank");
        this.name = name;
    }
    public void setAge(int age) {
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Age must be between 0 and 120");
        this.age = age;
    }
}
