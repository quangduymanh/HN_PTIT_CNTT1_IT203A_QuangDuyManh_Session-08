package Session08.Bai06.strategy;

public class WebsiteDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        double discount = amount * 0.1;
        System.out.println("Ap dung giam gia 10%: " + (int)discount);
        return amount - discount;
    }
}