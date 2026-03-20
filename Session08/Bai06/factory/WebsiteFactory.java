package Session08.Bai06.factory;

import Session08.Bai06.strategy.*;
import Session08.Bai06.payment.*;
import Session08.Bai06.notification.*;

public class WebsiteFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new WebsiteDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CreditCardPayment();
    }

    public NotificationService createNotificationService() {
        return new EmailNotification();
    }
}