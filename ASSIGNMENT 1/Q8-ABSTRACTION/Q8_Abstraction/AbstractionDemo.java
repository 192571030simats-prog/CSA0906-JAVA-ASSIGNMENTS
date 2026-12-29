abstract class Consultation {
    abstract double calculateFee();
    void showType() { System.out.println("Health-centre consultation"); }
}
interface Notifiable {
    void sendNotification(String message);
    default void notificationChannel() {
        System.out.println("Notification channel: SMS");
    }
}
interface Payable {
    void makePayment(double amount);
    static boolean isValidAmount(double amount) { return amount >= 0; }
}
class InPersonConsultation extends Consultation implements Notifiable, Payable {
    private double fee;
    InPersonConsultation(double fee) { this.fee = fee; }
    @Override double calculateFee() { return fee; }
    @Override public void sendNotification(String message) {
        System.out.println("Notification: " + message);
    }
    @Override public void makePayment(double amount) {
        if (Payable.isValidAmount(amount))
            System.out.println("Payment received: Rs." + amount);
        else System.out.println("Invalid payment amount");
    }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        InPersonConsultation c = new InPersonConsultation(500);
        c.showType();
        System.out.println("Fee: Rs." + c.calculateFee());
        c.sendNotification("Your appointment is confirmed");
        c.notificationChannel();
        c.makePayment(500);
    }
}
