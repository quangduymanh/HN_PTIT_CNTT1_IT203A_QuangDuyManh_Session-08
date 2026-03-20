package Session08.Bai06.factory;

import Session08.Bai06.strategy.*;
import Session08.Bai06.payment.*;
import Session08.Bai06.notification.*;

public class MobileAppFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new MobileDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new MomoPayment();
    }

    public NotificationService createNotificationService() {
        return new PushNotification();
    }
}