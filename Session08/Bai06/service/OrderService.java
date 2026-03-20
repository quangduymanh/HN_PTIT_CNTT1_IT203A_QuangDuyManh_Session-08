package Session08.Bai06.service;

import Session08.Bai06.factory.SalesChannelFactory;
import Session08.Bai06.strategy.DiscountStrategy;
import Session08.Bai06.payment.PaymentMethod;
import Session08.Bai06.notification.NotificationService;

public class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {
        this.discount = factory.createDiscountStrategy();
        this.payment = factory.createPaymentMethod();
        this.notification = factory.createNotificationService();
    }

    public void processOrder(double price, int quantity) {
        double total = price * quantity;
        double finalAmount = discount.applyDiscount(total);
        payment.pay(finalAmount);
        notification.notifyUser("Don hang thanh cong");
    }
}