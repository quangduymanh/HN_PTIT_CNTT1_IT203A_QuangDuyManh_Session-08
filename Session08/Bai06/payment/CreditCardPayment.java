package Session08.Bai06.payment;

public class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Xu ly thanh toan the tin dung: " + (int)amount);
    }
}