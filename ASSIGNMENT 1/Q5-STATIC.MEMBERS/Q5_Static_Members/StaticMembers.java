class CentrePatient {
    private static int nextToken = 1;
    private static int registeredCount = 0;
    private final int token;
    private final String name;

    CentrePatient(String name) {
        this.name = name;
        this.token = nextToken++;
        registeredCount++;
    }
    static int getRegisteredCount() { return registeredCount; }
    static void showNextToken() { System.out.println("Next token: " + nextToken); }
    void display() { System.out.println(name + " - Token " + token); }
}
public class StaticMembers {
    public static void main(String[] args) {
        CentrePatient p1 = new CentrePatient("Asha");
        CentrePatient p2 = new CentrePatient("Bala");
        p1.display(); p2.display();
        System.out.println("Registered patients: " + CentrePatient.getRegisteredCount());
        CentrePatient.showNextToken();
        System.out.println("Branch note: use a separate token counter per branch in a multi-branch system.");
    }
}
