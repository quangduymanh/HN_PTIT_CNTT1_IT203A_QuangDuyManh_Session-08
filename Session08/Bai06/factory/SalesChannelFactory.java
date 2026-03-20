package Session08.Bai06.factory;

import Session08.Bai06.strategy.*;
import Session08.Bai06.payment.*;
import Session08.Bai06.notification.*;

public interface SalesChannelFactory {
    DiscountStrategy createDiscountStrategy();
    PaymentMethod createPaymentMethod();
    NotificationService createNotificationService();
}