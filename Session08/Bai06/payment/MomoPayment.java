package Session08.Bai06.payment;

public class MomoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Xu ly thanh toan MoMo: " + (int)amount);
    }
}