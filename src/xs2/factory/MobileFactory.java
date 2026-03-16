package xs2.factory;

import xs2.discount.DiscountStrategy;
import xs2.discount.MobileDiscount;
import xs2.notification.NotificationService;
import xs2.notification.PushNotification;
import xs2.payment.MomoPayment;
import xs2.payment.PaymentMethod;

public class MobileFactory implements SalesChannelFactory{
    @Override
    public DiscountStrategy createDiscountStrategy() {
       return new MobileDiscount();
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new MomoPayment();
    }

    @Override
    public NotificationService createNotificationService() {
        return new PushNotification();
    }
}
