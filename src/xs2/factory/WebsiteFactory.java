package xs2.factory;

import xs2.notification.EmailNotification;
import xs2.discount.DiscountStrategy;
import xs2.discount.WebsiteDiscount;
import xs2.notification.NotificationService;
import xs2.payment.PaymentMethod;
import xs2.payment.WebsitePayment;

public class WebsiteFactory implements SalesChannelFactory{
    @Override
    public DiscountStrategy createDiscountStrategy() {
        return new WebsiteDiscount();
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new WebsitePayment();
    }

    @Override
    public NotificationService createNotificationService() {
        return new EmailNotification();
    }
}
