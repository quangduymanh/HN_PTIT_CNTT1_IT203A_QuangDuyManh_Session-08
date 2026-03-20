package Session08.Bai06.strategy;

public class POSDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        double discount = amount * 0.05;
        System.out.println("Ap dung giam gia 5%: " + (int)discount);
        return amount - discount;
    }
}