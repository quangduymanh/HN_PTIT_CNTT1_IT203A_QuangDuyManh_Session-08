package Session08.Bai06.payment;

public class CODPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toan khi nhan hang: " + (int)amount);
    }
}