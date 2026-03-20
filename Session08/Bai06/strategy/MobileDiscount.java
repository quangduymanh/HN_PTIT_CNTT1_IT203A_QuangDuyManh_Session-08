package Session08.Bai06.strategy;

public class MobileDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        double discount = amount * 0.15;
        System.out.println("Ap dung giam gia 15%: " + (int)discount);
        return amount - discount;
    }
}