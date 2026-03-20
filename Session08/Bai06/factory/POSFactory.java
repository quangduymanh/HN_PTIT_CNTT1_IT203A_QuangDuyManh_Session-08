package Session08.Bai06.factory;

import Session08.Bai06.strategy.*;
import Session08.Bai06.payment.*;
import Session08.Bai06.notification.*;

public class POSFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new POSDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CODPayment();
    }

    public NotificationService createNotificationService() {
        return new PrintReceipt();
    }
}