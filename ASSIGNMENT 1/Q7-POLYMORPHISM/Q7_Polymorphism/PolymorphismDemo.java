class Patient {
    String name;
    Patient(String name) { this.name = name; }
    int calculatePriority() { return 3; }
    int calculateFee(int baseFee) { return baseFee; } // overload 1
    int calculateFee(int baseFee, int discount) { return baseFee - discount; } // overload 2
    @Override public boolean equals(Object obj) {
        if (!(obj instanceof Patient)) return false;
        Patient other = (Patient) obj;
        return name.equals(other.name);
    }
    @Override public int hashCode() { return name.hashCode(); }
}
class SeniorPatient extends Patient {
    SeniorPatient(String name) { super(name); }
    @Override int calculatePriority() { return 2; }
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String name) { super(name); }
    @Override int calculatePriority() { return 1; }
}
public class PolymorphismDemo {
    public static void main(String[] args) {
        Patient[] patients = {
            new Patient("Anu"), new SeniorPatient("Bala"), new EmergencyPatient("Chitra")
        };
        for (Patient p : patients)
            System.out.println(p.name + " priority = " + p.calculatePriority());
        Patient p = new Patient("Anu");
        System.out.println("Overloaded fee: " + p.calculateFee(500, 50));
        System.out.println("Equal names: " + p.equals(new Patient("Anu")));
        System.out.println("Hash code: " + p.hashCode());
    }
}
