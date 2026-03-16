package xs2.factory;

import xs2.discount.DiscountStrategy;
import xs2.notification.NotificationService;
import xs2.payment.PaymentMethod;

public interface SalesChannelFactory {
    DiscountStrategy createDiscountStrategy();

    PaymentMethod createPaymentMethod();

    NotificationService createNotificationService();
}
